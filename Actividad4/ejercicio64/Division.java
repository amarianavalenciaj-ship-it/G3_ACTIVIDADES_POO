package ejercicio64;

public class Division {
    
    public static double calcularCociente(double numerador, double denominador) throws ArithmeticException {
        if (denominador == 0) {
            throw new ArithmeticException("El divisor no puede ser cero.");
        }
        return numerador / denominador;
    }
}