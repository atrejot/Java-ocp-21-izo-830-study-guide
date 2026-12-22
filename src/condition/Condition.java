package condition;

public class Condition
{
    public static void main(String[] args) {

        // < > >= <=: solo funcionan con numeros incluido el char, no funcionan con boolean ni object
        // == != solo funcionan con numeros con boolean y con referencias con referencias compara si es el mismo objeto

        System.out.println(5 == 5.0); // true pasa a 5
        System.out.println('a' == 97); // true
        // System.out.println(5 == "5"); // no compila tipos incopatibles
        // System.out.println( true == 1); // no compila tipo de datos incompatiles
        // System.out.println("a" > "b"); // > solo compara numeros


    }
}
