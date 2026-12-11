package agenda.datos;

import agenda.modelo.Contacto;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ArchivoContactos {

    private static final byte[] SALTO_LINEA = System.lineSeparator().getBytes(StandardCharsets.UTF_8);

    private final Path ruta;

    public ArchivoContactos(Path ruta) {
        this.ruta = ruta.toAbsolutePath();
    }

    public Path getRuta() {
        return ruta;
    }

    // CREATE: agrega un contacto al final del archivo.
    public void crear(Contacto nuevo) throws IOException, AgendaException {
        for (Contacto existente : leerTodos()) {
            if (existente.tieneNombre(nuevo.getNombre())) {
                throw new AgendaException("Ya existe un contacto llamado \"" + existente.getNombre() + "\".");
            }
            if (existente.getNumero().equals(nuevo.getNumero())) {
                throw new AgendaException("El número " + nuevo.getNumero()
                        + " ya pertenece a \"" + existente.getNombre() + "\".");
            }
        }

        try (RandomAccessFile raf = new RandomAccessFile(ruta.toFile(), "rw")) {
            // Si alguien editó el archivo a mano y la última línea no termina en salto, se agrega uno.
            if (raf.length() > 0) {
                raf.seek(raf.length() - 1);
                int ultimoByte = raf.read();
                if (ultimoByte != '\n' && ultimoByte != '\r') {
                    raf.write(SALTO_LINEA);
                }
            }
            raf.seek(raf.length());
            escribirLinea(raf, nuevo.aLineaArchivo());
        }
    }

    // READ: devuelve todos los contactos guardados en el archivo.
    public List<Contacto> leerTodos() throws IOException, AgendaException {
        asegurarArchivo();
        List<Contacto> contactos = new ArrayList<>();

        try (RandomAccessFile raf = new RandomAccessFile(ruta.toFile(), "r")) {
            int numeroLinea = 0;
            while (raf.getFilePointer() < raf.length()) {
                numeroLinea++;
                String linea = leerLinea(raf);
                if (linea.isBlank()) {
                    continue;
                }
                try {
                    contactos.add(Contacto.desdeLineaArchivo(linea));
                } catch (IllegalArgumentException e) {
                    // No se omite la línea: si luego se reescribiera el archivo, ese dato se perdería.
                    throw new AgendaException("La línea " + numeroLinea + " de " + ruta.getFileName()
                            + " no es válida (" + e.getMessage() + "). Corríjala para continuar.");
                }
            }
        }
        return contactos;
    }

    // READ: busca un contacto por su nombre.
    public Optional<Contacto> buscar(String nombre) throws IOException, AgendaException {
        for (Contacto contacto : leerTodos()) {
            if (contacto.tieneNombre(nombre)) {
                return Optional.of(contacto);
            }
        }
        return Optional.empty();
    }

    // UPDATE: cambia el número del contacto que tiene el nombre indicado.
    public void actualizar(Contacto actualizado) throws IOException, AgendaException {
        List<Contacto> contactos = leerTodos();
        int posicion = indiceDe(contactos, actualizado.getNombre());
        if (posicion < 0) {
            throw new AgendaException("No existe un contacto llamado \"" + actualizado.getNombre() + "\".");
        }
        for (int i = 0; i < contactos.size(); i++) {
            if (i != posicion && contactos.get(i).getNumero().equals(actualizado.getNumero())) {
                throw new AgendaException("El número " + actualizado.getNumero()
                        + " ya pertenece a \"" + contactos.get(i).getNombre() + "\".");
            }
        }

        // Se conserva el nombre tal como estaba escrito en el archivo.
        String nombreOriginal = contactos.get(posicion).getNombre();
        contactos.set(posicion, new Contacto(nombreOriginal, actualizado.getNumero()));
        reescribir(contactos);
    }

    // DELETE: elimina el contacto que tiene el nombre indicado.
    public Contacto eliminar(String nombre) throws IOException, AgendaException {
        List<Contacto> contactos = leerTodos();
        int posicion = indiceDe(contactos, nombre);
        if (posicion < 0) {
            throw new AgendaException("No existe un contacto llamado \"" + nombre.trim() + "\".");
        }
        Contacto eliminado = contactos.remove(posicion);
        reescribir(contactos);
        return eliminado;
    }

    private static int indiceDe(List<Contacto> contactos, String nombre) {
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).tieneNombre(nombre)) {
                return i;
            }
        }
        return -1;
    }

    // Crea el archivo vacío si todavía no existe.
    private void asegurarArchivo() throws IOException {
        if (!Files.exists(ruta)) {
            Files.createFile(ruta);
        }
    }

    // Escribe todos los contactos en un archivo temporal y luego reemplaza el original, como hace la guía para Update y Delete.
    private void reescribir(List<Contacto> contactos) throws IOException {
        Path temporal = Files.createTempFile(ruta.getParent(), "contactos-", ".tmp");
        try {
            try (RandomAccessFile tmp = new RandomAccessFile(temporal.toFile(), "rw")) {
                for (Contacto contacto : contactos) {
                    escribirLinea(tmp, contacto.aLineaArchivo());
                }
            }
            try {
                Files.move(temporal, ruta, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporal, ruta, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporal);
        }
    }

    private static void escribirLinea(RandomAccessFile raf, String texto) throws IOException {
        // writeBytes() de la guía descarta parte de cada carácter; con UTF-8 se conservan tildes y ñ.
        raf.write(texto.getBytes(StandardCharsets.UTF_8));
        raf.write(SALTO_LINEA);
    }

    private static String leerLinea(RandomAccessFile raf) throws IOException {
        // readLine() convierte cada byte en un carácter; se reconstruye el texto UTF-8 original.
        String bytesComoTexto = raf.readLine();
        return new String(bytesComoTexto.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
    }
}
