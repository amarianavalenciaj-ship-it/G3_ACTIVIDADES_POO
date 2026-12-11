package agenda.vista;

import agenda.datos.AgendaException;
import agenda.datos.ArchivoContactos;
import agenda.modelo.Contacto;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Formulario de la agenda con los botones Create, Read, Update y Delete.
 *
 * <p>Muestra los datos del contacto en dos campos de texto y la lista completa
 * de contactos en una tabla. Cada botón llama a la operación correspondiente de
 * {@link ArchivoContactos}.</p>
 */
public class FormularioContactos extends JPanel {

    private static final Color COLOR_EXITO = new Color(0, 120, 60);
    private static final Color COLOR_ERROR = new Color(180, 30, 30);

    private final ArchivoContactos archivo;

    private final JTextField txtNombre = new JTextField(22);
    private final JTextField txtNumero = new JTextField(22);
    private final JButton btnCreate = new JButton("Crear");
    private final JButton btnRead = new JButton("Leer");
    private final JButton btnUpdate = new JButton("Actualizar");
    private final JButton btnDelete = new JButton("Eliminar");
    private final JButton btnLimpiar = new JButton("Limpiar");
    private final DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"Nombre", "Número"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modeloTabla);
    private final JLabel lblEstado = new JLabel(" ");

    public FormularioContactos(ArchivoContactos archivo) {
        this.archivo = archivo;
        construirInterfaz();
        registrarEventos();
        cargarTabla();
    }

    // ---------------------------------------------------------------- interfaz

    private void construirInterfaz() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Agenda de contactos");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));

        JPanel superior = new JPanel(new BorderLayout(10, 10));
        superior.add(titulo, BorderLayout.NORTH);
        superior.add(crearPanelDatos(), BorderLayout.CENTER);
        superior.add(crearPanelBotones(), BorderLayout.SOUTH);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Contactos guardados en " + archivo.getRuta().getFileName()));
        scroll.setPreferredSize(new Dimension(460, 220));

        add(superior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);
    }

    private JPanel crearPanelDatos() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Datos del contacto"));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 8, 5, 8);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        panel.add(new JLabel("Nombre:"), c);
        c.gridy = 1;
        panel.add(new JLabel("Número:"), c);

        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridy = 0;
        panel.add(txtNombre, c);
        c.gridy = 1;
        panel.add(txtNumero, c);

        txtNombre.setToolTipText("Nombre del contacto (sin el carácter '!')");
        txtNumero.setToolTipText("Solo dígitos, entre 7 y 15");
        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnCreate.setToolTipText("Agrega un contacto nuevo");
        btnRead.setToolTipText("Busca por nombre; si el nombre está vacío, recarga la lista");
        btnUpdate.setToolTipText("Cambia el número del contacto con ese nombre");
        btnDelete.setToolTipText("Elimina el contacto con ese nombre");
        btnLimpiar.setToolTipText("Vacía los campos del formulario");
        panel.add(btnCreate);
        panel.add(btnRead);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnLimpiar);
        return panel;
    }

    private void registrarEventos() {
        btnCreate.addActionListener(e -> crear());
        btnRead.addActionListener(e -> leer());
        btnUpdate.addActionListener(e -> actualizar());
        btnDelete.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());

        // Al seleccionar una fila, sus datos pasan al formulario.
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0) {
                txtNombre.setText((String) modeloTabla.getValueAt(fila, 0));
                txtNumero.setText((String) modeloTabla.getValueAt(fila, 1));
            }
        });
    }

    // -------------------------------------------------------------- operaciones

    // Botón Create.
    private void crear() {
        try {
            Contacto contacto = new Contacto(txtNombre.getText(), txtNumero.getText());
            archivo.crear(contacto);
            cargarTabla();
            seleccionar(contacto.getNombre());
            mostrarExito("Contacto \"" + contacto.getNombre() + "\" creado.");
        } catch (IllegalArgumentException | AgendaException e) {
            mostrarError(e.getMessage());
        } catch (IOException e) {
            mostrarErrorArchivo(e);
        }
    }

    // Botón Read: busca por nombre o, si no hay nombre, recarga toda la lista.
    private void leer() {
        String nombre = txtNombre.getText().trim();
        try {
            if (nombre.isEmpty()) {
                int total = cargarTabla();
                mostrarExito("Se leyeron " + total + " contacto(s) del archivo.");
                return;
            }
            Optional<Contacto> encontrado = archivo.buscar(nombre);
            cargarTabla();
            if (encontrado.isPresent()) {
                Contacto contacto = encontrado.get();
                txtNombre.setText(contacto.getNombre());
                txtNumero.setText(contacto.getNumero());
                seleccionar(contacto.getNombre());
                mostrarExito("Contacto encontrado: " + contacto + ".");
            } else {
                txtNumero.setText("");
                mostrarError("No existe un contacto llamado \"" + nombre + "\".");
            }
        } catch (AgendaException e) {
            mostrarError(e.getMessage());
        } catch (IOException e) {
            mostrarErrorArchivo(e);
        }
    }

    // Botón Update: cambia el número del contacto con el nombre indicado.
    private void actualizar() {
        try {
            Contacto contacto = new Contacto(txtNombre.getText(), txtNumero.getText());
            archivo.actualizar(contacto);
            cargarTabla();
            seleccionar(contacto.getNombre());
            mostrarExito("Contacto \"" + contacto.getNombre() + "\" actualizado.");
        } catch (IllegalArgumentException | AgendaException e) {
            mostrarError(e.getMessage());
        } catch (IOException e) {
            mostrarErrorArchivo(e);
        }
    }

    // Botón Delete: elimina el contacto con el nombre indicado, previa confirmación.
    private void eliminar() {
        try {
            String nombre = Contacto.validarNombre(txtNombre.getText());
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar el contacto \"" + nombre + "\"?", "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }
            Contacto eliminado = archivo.eliminar(nombre);
            cargarTabla();
            limpiarCampos();
            mostrarExito("Contacto \"" + eliminado.getNombre() + "\" eliminado.");
        } catch (IllegalArgumentException | AgendaException e) {
            mostrarError(e.getMessage());
        } catch (IOException e) {
            mostrarErrorArchivo(e);
        }
    }

    private void limpiar() {
        limpiarCampos();
        lblEstado.setText(" ");
    }

    // ---------------------------------------------------------------- utilidades

    // Vuelve a leer el archivo y muestra sus contactos en la tabla. Devuelve cuántos hay.
    private int cargarTabla() {
        modeloTabla.setRowCount(0);
        try {
            List<Contacto> contactos = archivo.leerTodos();
            for (Contacto contacto : contactos) {
                modeloTabla.addRow(new Object[]{contacto.getNombre(), contacto.getNumero()});
            }
            return contactos.size();
        } catch (AgendaException e) {
            mostrarError(e.getMessage());
        } catch (IOException e) {
            mostrarErrorArchivo(e);
        }
        return 0;
    }

    private void seleccionar(String nombre) {
        for (int fila = 0; fila < modeloTabla.getRowCount(); fila++) {
            if (((String) modeloTabla.getValueAt(fila, 0)).equalsIgnoreCase(nombre)) {
                tabla.setRowSelectionInterval(fila, fila);
                tabla.scrollRectToVisible(tabla.getCellRect(fila, 0, true));
                return;
            }
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtNumero.setText("");
        tabla.clearSelection();
        txtNombre.requestFocusInWindow();
    }

    private void mostrarExito(String mensaje) {
        lblEstado.setForeground(COLOR_EXITO);
        lblEstado.setText(mensaje);
    }

    private void mostrarError(String mensaje) {
        lblEstado.setForeground(COLOR_ERROR);
        lblEstado.setText(mensaje);
        JOptionPane.showMessageDialog(this, mensaje, "Agenda de contactos", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarErrorArchivo(IOException e) {
        mostrarError("No se pudo acceder al archivo " + archivo.getRuta() + ": " + e.getMessage());
    }
}
