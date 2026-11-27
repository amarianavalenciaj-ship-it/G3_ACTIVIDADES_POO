package ejercicio85;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class VentanaHabitaciones extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel[] habitaciones = new JLabel[10];
    private JLabel[] disponibles = new JLabel[10];
    private JLabel habitacionSeleccionada;
    private JSpinner campoHabitacionSeleccionada;
    private SpinnerNumberModel modeloSpinner;
    private JButton botonAceptar;
    private Hotel hotel;

    public VentanaHabitaciones(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Habitaciones");
        setSize(760, 260);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        for (int i = 0; i < 10; i++) {
            int col = i % 5;
            int row = i / 5;
            int x = 20 + (col * 140);
            int y = (row == 0) ? 30 : 120;

            habitaciones[i] = new JLabel("Habitación " + (i + 1));
            habitaciones[i].setBounds(x, y, 130, 23);

            disponibles[i] = new JLabel("Disponible");
            disponibles[i].setBounds(x, y + 20, 100, 23);

            Habitacion hab = hotel.listaHabitaciones.elementAt(i);
            if (!hab.getDisponible()) {
                disponibles[i].setText("No disponible");
            }

            contenedor.add(habitaciones[i]);
            contenedor.add(disponibles[i]);
        }

        habitacionSeleccionada = new JLabel("Habitación a reservar:");
        habitacionSeleccionada.setBounds(250, 180, 135, 23);

        campoHabitacionSeleccionada = new JSpinner();
        modeloSpinner = new SpinnerNumberModel(1, 1, 10, 1);
        campoHabitacionSeleccionada.setModel(modeloSpinner);
        campoHabitacionSeleccionada.setBounds(380, 180, 45, 23);

        botonAceptar = new JButton("Aceptar");
        botonAceptar.setBounds(500, 180, 100, 23);
        botonAceptar.addActionListener(this);

        contenedor.add(habitacionSeleccionada);
        contenedor.add(campoHabitacionSeleccionada);
        contenedor.add(botonAceptar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonAceptar) {
            int habitacion = (int) campoHabitacionSeleccionada.getValue();
            if (!hotel.buscarHabitacionOcupada(habitacion)) {
                VentanaIngreso ventanaIngreso = new VentanaIngreso(hotel, habitacion);
                setVisible(false);
                ventanaIngreso.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "La habitación está ocupada",
                        "Mensaje", JOptionPane.INFORMATION_MESSAGE, null);
            }
        }
    }
}