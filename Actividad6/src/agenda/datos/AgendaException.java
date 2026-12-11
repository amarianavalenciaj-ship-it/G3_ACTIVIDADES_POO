package agenda.datos;

// Error de una operación de la agenda que debe mostrarse al usuario, por ejemplo un contacto duplicado o inexistente
public class AgendaException extends Exception {

    private static final long serialVersionUID = 1L;

    public AgendaException(String mensaje) {
        super(mensaje);
    }
}
