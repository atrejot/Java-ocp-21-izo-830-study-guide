package condition.condition;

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

        // cortocircuito para operadores de condiciones
        // los operadores && y || son cortocircuito, para && si el lado izquierdo es false la condicion es false y no
        // evalua el lado derecho, para || si el lado izquierdo es true el resultado es true y ya no evalua el lado derecho


        // Resultado de a es 5, porque ++a nunca se itero poque la condicion de la izquierda es false
        int a = 5;
        if (false && ++a > 0) {}
        System.out.println("Valor de a: " + a);

        // Al no aplicar cortocircuito & el operador recorre todas las condiciones
        if (false & ++a > 0){}
        System.out.println("Valor de a sin cortocircuito: " + a);

        // al utilizar || es cortocircuito y solo evalua la parte de izquierda y como se cumple retorna true
        a = 5;
        boolean r = (a > 3) || (++a > 0);
        System.out.println("Valor de r: " + a);

        // Operadores por mayor precendencia del mayor al menor
        /**
         * 1.- ! ++ -- (operadores unitarios)
         * 2.- * / %
         * 3.- + -
         * 4.- < > <= >
         * 5.- &
         * 6.-
         * 7.- |
         * 9.- &&
         * 10.- ||
         * 11-. ?:
         * 12.- = += -= (asignación)
         */

        // Valore de precedencia de operadores
        System.out.println("\nValor de precedencia de operadores: " + (true || false && false)); // true
        System.out.println("Valor de precedencia de operadores: " + (!true == false)); // true




    }
}
