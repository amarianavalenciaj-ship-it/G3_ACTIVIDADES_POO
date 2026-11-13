package ejercicio65;

public class Vendedor {
    String firstName;
    String lastName;
    int age;

     Vendedor(String firstName, String lastName){
         this.firstName = firstName;
         this.lastName = lastName;

    }

    void print(){
        System.out.println("Nombre del Vendedor: " + this.firstName);
        System.out.println("Apellido del vendedor: " + this.lastName);
        System.out.println("Edad del Vendedor: " + this.age);
    }

    String sellerString() {
        return String.format("""
                Información del Vendedor:
                Nombre: %s
                Apellido: %s
                Edad: %d
                """, this.firstName, this.lastName, this.age);
    }

    void checkAge(int age){
        if (age < 0 || age > 120) {
                throw new IllegalArgumentException("La edad del vendedor debe estar en el rango de 0 a 120.");
        }
        if (age < 18) {
            throw new IllegalArgumentException("El vendedor debe tener 18 años o más.");
        }
        this.age = age;
    }
}