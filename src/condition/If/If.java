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
    }
}
