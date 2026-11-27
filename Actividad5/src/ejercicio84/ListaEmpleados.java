package ejercicio84;

import java.util.Vector;

public class ListaEmpleados {
    public Vector<Empleado> lista;
    public double totalNomina = 0;

    public ListaEmpleados() {
        lista = new Vector<>();
    }

    public void agregarEmpleado(Empleado a) {
        lista.add(a);
    }

    public double calcularTotalNomina() {
        totalNomina = 0;
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            totalNomina += e.calcularNomina();
        }
        return totalNomina;
    }

    public String[][] obtenerMatriz() {
        String[][] datos = new String[lista.size()][3];
        totalNomina = 0;
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            datos[i][0] = e.getNombre();
            datos[i][1] = e.getApellidos();
            datos[i][2] = String.format("%.2f", e.calcularNomina());
            totalNomina += e.calcularNomina();
        }
        return datos;
    }

    public String convertirTexto() {
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            texto.append("Nombre = ").append(e.getNombre()).append("\n")
                 .append("Apellidos = ").append(e.getApellidos()).append("\n")
                 .append("Cargo = ").append(e.getCargo()).append("\n")
                 .append("Género = ").append(e.getGenero()).append("\n")
                 .append("Salario = $").append(e.getSalarioDia()).append("\n")
                 .append("Días trabajados = ").append(e.getDiasTrabajados()).append("\n")
                 .append("Otros ingresos = $").append(e.getOtrosIngresos()).append("\n")
                 .append("Pagos salud = $").append(e.getPagosSalud()).append("\n")
                 .append("Aportes pensiones = $").append(e.getAportePensiones()).append("\n")
                 .append("---------\n");
        }
        texto.append("Total nómina = $").append(String.format("%.2f", calcularTotalNomina()));
        return texto.toString();
    }
}