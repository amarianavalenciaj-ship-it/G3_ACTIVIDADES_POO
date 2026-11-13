package ejercicio66;

public class CalculosNumericos {
    // Nota profesor: al estar usando interfaz; el manejo de las ex se realiza
    // en el actionPerformed del botón, ya que se desea retornar el double del resultado y
    // no simplemente imprimirlo como en el ejemplo
    static double calculateNapierianLogarithm(double value){
        if(value < 0){
            throw new ArithmeticException("El valor debe ser un número positivo ");
        }
        return Math.log(value);
    }

    static double calculateSquareRoot(double value){
        if(value < 0){
            throw new ArithmeticException("El valor debe ser un número positivo ");
        }
        return Math.sqrt(value);
    }
}
