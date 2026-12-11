package ejercicio85;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class Hotel {
    public Vector<Habitacion> listaHabitaciones;

    public Hotel() {
        listaHabitaciones = new Vector<>();
        for (int i = 1; i <= 5; i++) {
            listaHabitaciones.add(new Habitacion(i, true, 120000));
        }
        for (int i = 6; i <= 10; i++) {
            listaHabitaciones.add(new Habitacion(i, true, 160000));
        }
    }

    public String buscarFechaIngresoHabitacion(int numero) {
        for (int i = 0; i < listaHabitaciones.size(); i++) {
            Habitacion habitacion = listaHabitaciones.elementAt(i);
            if (habitacion.getNumeroHabitacion() == numero) {
                Date fecha = habitacion.getHuesped().getFechaIngreso();
                DateFormat formatoFecha = new SimpleDateFormat("yyyy/MM/dd");
                return formatoFecha.format(fecha);
            }
        }
        return "";
    }

    public boolean buscarHabitacionOcupada(int numero) {
        for (int i = 0; i < listaHabitaciones.size(); i++) {
            Habitacion habitacion = listaHabitaciones.elementAt(i);
            if (habitacion.getNumeroHabitacion() == numero && !habitacion.getDisponible()) {
                return true;
            }
        }
        return false;
    }
}