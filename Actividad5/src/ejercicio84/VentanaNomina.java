package ejercicio84;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaNomina extends JFrame {
    private Container contenedor;
    private ListaEmpleados lista;
    private JLabel empleados, nomina;
    private JTable tabla;

    public VentanaNomina(ListaEmpleados lista) {
        this.lista = lista;
        inicio();
        setTitle("Nómina de Empleados");
        setSize(360, 250);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        empleados = new JLabel("Lista de empleados:");
        empleados.setBounds(20, 10, 150, 23);

        String[][] datos = lista.obtenerMatriz();
        String[] titulos = { "NOMBRE", "APELLIDOS", "SUELDO" };

        DefaultTableModel model = new DefaultTableModel(datos, titulos);
        tabla = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 45, 310, 110);

        nomina = new JLabel("Total nómina mensual = $ " + String.format("%.2f", lista.totalNomina));
        nomina.setBounds(20, 170, 300, 23);

        contenedor.add(empleados);
        contenedor.add(scroll);
        contenedor.add(nomina);
    }
}