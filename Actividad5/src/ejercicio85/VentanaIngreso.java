package ejercicio85;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class VentanaIngreso extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion, nombre, apellidos, documentoIdentidad, huesped, fechaIngreso;
    private JTextField campoNombre, campoApellidos, campoDocumentoIdentidad, campoFechaIngreso;
    private JButton aceptar, cancelar;
    private int numeroHabitacionReservada;
    private Hotel hotel;

    public VentanaIngreso(Hotel hotel, int numeroHabitacionReservada) {
        this.hotel = hotel;
        this.numeroHabitacionReservada = numeroHabitacionReservada;
        inicio();
        setTitle("Ingreso");
        setSize(290, 250);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 3, 3, 3);

        habitacion = new JLabel("Habitación: " + numeroHabitacionReservada);
        c.gridx = 0; c.gridy = 0;
        contenedor.add(habitacion, c);

        fechaIngreso = new JLabel("Fecha (aaaa-mm-dd):");
        c.gridx = 0; c.gridy = 1;
        contenedor.add(fechaIngreso, c);

        campoFechaIngreso = new JTextField();
        c.gridx = 1; c.gridy = 1;
        contenedor.add(campoFechaIngreso, c);

        huesped = new JLabel("Huésped");
        c.gridx = 0; c.gridy = 2;
        contenedor.add(huesped, c);

        nombre = new JLabel("Nombre:");
        c.gridx = 0; c.gridy = 3;
        contenedor.add(nombre, c);

        campoNombre = new JTextField();
        c.gridx = 1; c.gridy = 3;
        contenedor.add(campoNombre, c);

        apellidos = new JLabel("Apellidos:");
        c.gridx = 0; c.gridy = 4;
        contenedor.add(apellidos, c);

        campoApellidos = new JTextField();
        c.gridx = 1; c.gridy = 4;
        contenedor.add(campoApellidos, c);

        documentoIdentidad = new JLabel("Doc. Identidad:");
        c.gridx = 0; c.gridy = 5;
        contenedor.add(documentoIdentidad, c);

        campoDocumentoIdentidad = new JTextField();
        c.gridx = 1; c.gridy = 5;
        contenedor.add(campoDocumentoIdentidad, c);

        aceptar = new JButton("Aceptar");
        c.gridx = 0; c.gridy = 6;
        contenedor.add(aceptar, c);
        aceptar.addActionListener(this);

        cancelar = new JButton("Cancelar");
        c.gridx = 1; c.gridy = 6;
        contenedor.add(cancelar, c);
        cancelar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == aceptar) {
            int posicion = -1;
            for (int i = 0; i < hotel.listaHabitaciones.size(); i++) {
                Habitacion hab = hotel.listaHabitaciones.elementAt(i);
                if (hab.getNumeroHabitacion() == this.numeroHabitacionReservada) {
                    try {
                        posicion = i;
                        String fechaIngresada = campoFechaIngreso.getText().trim();
                        String nom = campoNombre.getText().trim();
                        String ape = campoApellidos.getText().trim();
                        if (nom.isEmpty() || ape.isEmpty()) {
                            throw new IllegalArgumentException();
                        }

                        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
                        formatoFecha.setLenient(false);
                        Date fecha = formatoFecha.parse(fechaIngresada);

                        Huesped nuevoHuesped = new Huesped(nom, ape,
                                Integer.parseInt(campoDocumentoIdentidad.getText().trim()));
                        nuevoHuesped.setFechaIngreso(fecha);

                        hab.setHuesped(nuevoHuesped);
                        hab.setDisponible(false);
                        hotel.listaHabitaciones.set(posicion, hab);

                        JOptionPane.showMessageDialog(this, "El huésped ha sido registrado",
                                "Mensaje", JOptionPane.INFORMATION_MESSAGE, null);
                        setVisible(false);
                        break;
                    } catch (ParseException e) {
                        JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado",
                                "Mensaje", JOptionPane.ERROR_MESSAGE);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }

        if (evento.getSource() == cancelar) {
            setVisible(false);
        }
    }
}