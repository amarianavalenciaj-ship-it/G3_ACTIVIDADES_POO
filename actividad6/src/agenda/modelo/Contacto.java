package agenda.modelo;

import java.util.regex.Pattern;

// Representa un contacto de la agenda: un nombre y un número telefónico.
// <p>En el archivo de texto cada contacto ocupa una línea con el formato
// {@code nombre!numero}, igual que en el material guía.</p>
public class Contacto {

    // Carácter que separa el nombre del número dentro del archivo.
    public static final String SEPARADOR = "!";

    private static final Pattern PATRON_NUMERO = Pattern.compile("\\d{7,15}");
    private static final int LONGITUD_MAXIMA_NOMBRE = 50;

    private final String nombre;
    private final String numero;

    /**
     * Crea un contacto validando sus datos.
     *
     * @throws IllegalArgumentException si el nombre o el número no son válidos
     */
    public Contacto(String nombre, String numero) {
        this.nombre = validarNombre(nombre);
        this.numero = validarNumero(numero);
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumero() {
        return numero;
    }

    // Indica si este contacto tiene el nombre dado (sin distinguir mayúsculas).
    public boolean tieneNombre(String otroNombre) {
        return otroNombre != null && nombre.equalsIgnoreCase(otroNombre.trim());
    }

    // Convierte el contacto en la línea que se guarda en el archivo.
    public String aLineaArchivo() {
        return nombre + SEPARADOR + numero;
    }

    /**
     * Construye un contacto a partir de una línea del archivo.
     *
     * @throws IllegalArgumentException si la línea no tiene el formato nombre!numero
     */
    public static Contacto desdeLineaArchivo(String linea) {
        int posicion = linea.indexOf(SEPARADOR);
        if (posicion < 0) {
            throw new IllegalArgumentException("falta el separador '" + SEPARADOR + "'");
        }
        return new Contacto(linea.substring(0, posicion), linea.substring(posicion + 1));
    }

    // Valida y normaliza el nombre (quita espacios al inicio y al final).
    public static String validarNombre(String nombre) {
        String limpio = nombre == null ? "" : nombre.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (limpio.contains(SEPARADOR)) {
            throw new IllegalArgumentException("El nombre no puede contener el carácter '" + SEPARADOR + "'.");
        }
        if (limpio.length() > LONGITUD_MAXIMA_NOMBRE) {
            throw new IllegalArgumentException("El nombre admite máximo " + LONGITUD_MAXIMA_NOMBRE + " caracteres.");
        }
        return limpio;
    }

    // Valida y normaliza el número: solo dígitos, entre 7 y 15.
    public static String validarNumero(String numero) {
        String limpio = numero == null ? "" : numero.trim();
        if (!PATRON_NUMERO.matcher(limpio).matches()) {
            throw new IllegalArgumentException("El número debe tener solo dígitos (entre 7 y 15).");
        }
        return limpio;
    }

    @Override
    public String toString() {
        return nombre + " (" + numero + ")";
    }
}
