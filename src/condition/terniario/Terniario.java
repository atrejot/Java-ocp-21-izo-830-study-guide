package condition.terniario;

public class Terniario {
    public static void main(String[] args) {

        // Se llama terniario porque tiene tres operadores, es una forma corte escribir el
        // if-else

        System.out.println("\nOperadores terniarios");
        int a = 18;
        String value = a >= 18 ? "Mayor edad" : "Menor edad";
        System.out.println(value);

        // Es una expresion y no una sentencia, produce un valor  y no se pude escribir en una linea
        System.out.println("\nValidación de expresion y sentencia");
        a = 10;
        //a > 20 ? true : false; // Error
        System.out.println("El resultado es " + (a > 20 ? true : false));

        // Siempre se evalua solo una de las ramas
        //int x = true ? 1 : "uno";        // "uno" no es int
        Object o = true ? 1 : "uno";     // los dos son Object
        var v = true ? 1 : "uno";        // v tiene un tipo común (Object y
        var v = true ? 1 : "uno";        // v tiene un tipo común (Object y
        
    }
}
