package agenda;

import agenda.datos.ArchivoContactos;
import agenda.vista.FormularioContactos;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.nio.file.Path;

public class Main {

    private static final String NOMBRE_ARCHIVO = "contactos.txt";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Si falla, Swing usa su apariencia por defecto.
            }

            ArchivoContactos archivo = new ArchivoContactos(Path.of(NOMBRE_ARCHIVO));

            JFrame ventana = new JFrame("Directorio de contactos");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setContentPane(new FormularioContactos(archivo));
            ventana.pack();
            ventana.setMinimumSize(ventana.getSize());
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
