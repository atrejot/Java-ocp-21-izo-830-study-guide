package condition.If;

public class If {
    public static void main(String[] args) {

        // Ejercicion de if
        // If ejecuta un bloque de codigo solo si la condición se cumple

        int edad = 20;
        if (edad >= 18){
            System.out.println("Mayor de edad");
        }

        // Uso correcto de llaves
        // Si no se ponen llaves, el if solo controla la primer sentencia que le sigue
        int a = 5;
        if (a > 10)
            System.out.println("Impresion de A");
            System.out.println("Impresion de B");

        // La sangria no representa nada, por lo tanto el resultado es B

        // Para ; lo que hace es terminar una sentencia
        a = 10;
        if (a > 10); {
            System.out.println("Impresion de A"); // La impresión siempre se realiza
        }


        // Condicion false
        // Java hizo una exepcion y el false si esta permitido pero solo en el if
        if (false){} // Si esta permitido en java
        // while(false){} // No esta permitido


        // else if
        // Sirve para comparar varias condiciones en orden, se evaluan de izquierda a derecha de arriba abajo
        // Solo se ejecuta la 1ra que sea true
        a = 20;
        if (a > 10){
            System.out.println("\n A");
        } else if (a == 20) {
            System.out.println("B");
        } else if (a == 21) {
            System.out.println("C");
        } else {
            System.out.printf("D");
        }

        // else if no es una palabra especial simplemente es un if dentro de otro
        // if ().. else ... if

        // El orden de if importa
        System.out.println("\n Orden de if");
        a = 30;
        if (a == 30) {
            System.out.println("A"); // Esta linea es la primera que se ejecuta
        } else if (a == 30){
            System.out.println("B");
        }

        // If anidado
        // el else siempre pertenece al if mas cercano que no se ha cerrado con un else, sin importar la sangria
        System.out.println("\n If anidado");
        a = 20;
        if (a == 20) {
            if (a == 20){
                System.out.println("El numero es 20 paso por dos validaciones");
            }
        } else {
            System.out.println("El numero no es 20");
        }

    }
}
