package ejercicio64;

import javax.swing.SwingUtilities;public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaDivision ventana = new VentanaDivision();
            ventana.setVisible(true);
        });
    }
}