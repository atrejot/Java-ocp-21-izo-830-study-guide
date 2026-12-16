package data.type.reference;

import jdk.swing.interop.SwingInterOpUtils;

import java.io.ObjectInputFilter;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/** Tipos de datos por referencia */

public class TypeReference {

    String isStringLocal;

    public static void main(String[] args){

        // Variable String inicializada en null para evitar error
        String name = null;

        System.out.println("\n Inicializador de variables de referencia");
        System.out.println("Valor de string sin inicializar: " + name);

        // NullpointerExeption (NPE)
        // Se lanza NPE cuando se intenta acceder a un objeto en null
        // Declaración en null
        String npe = null;

        // Lanza NPE
        // npe.toUpperCase(); // NPE
        // npe.length(); // NPE

        // Lo que no lanza un NPE
        System.out.println(npe);
        System.out.println("Valsor de string null: " + npe);
        String copyNpe = npe; // Copiar referencia de memoria


        // instanceof
        // Valida si un ojeto es de tipo concreto
        String inInstanceof = "dif";
        System.out.println(inInstanceof instanceof String); // true
        System.out.println(inInstanceof instanceof Object); // true


        // Creación de objetos
        // Perro perro = new Perro(); // Con new para llamar al constructor
        String a = "nombre"; // Literal con string
        Integer i = 10; // Autoboxing (Conversion de un tipo primitivo a su clase)
        int[] x = {1,2,3}; // Lista de arreglos
        // var lista = ArrayList<String>(); // Lista de array


        // Asignación de una referencia, copia la dirección no el objeto
        StringBuilder nameOfStringBuilder = new StringBuilder("hola"); // Creación de string builder
        StringBuilder secondNameOfStringBuilder = nameOfStringBuilder; //Asignación de dirección de objeto
        secondNameOfStringBuilder.append(" Mundo"); // Asignación de nuevos valores
        System.out.println("\n Asignación de referencia");
        System.out.println("Valor de string builder: " + nameOfStringBuilder);

        // .equals() y ==
        // La principal diferencia es que .equals() realiza la comparación del valor y ==
        // hace la comparación de la dirección de memoria
        String aEquals = "a"; // Valor 1
        String bEquals = "a"; // Valor 2
        System.out.println(aEquals == bEquals); // false: realiza la compración de dirección de memoria
        System.out.println(aEquals.equals(bEquals));// true: realiza la comparación del valor

        // Si una clase no sobrescribe el equeal(), hereda del object y seria lo mismo que ==
        // Class Perro{String: "Perro"}; // Declaración de class perro
        // Perro perro1 = new Perro("perro"); Declaración de objeto 1
        // Perro perro2 = new Perro("perro"); // Declaración de objeto 2
        // perro1.equeals(perro2); // false; comparación de dirección de memoria


        // == Contra tipos de datos distintos
        System.out.println("\n == Contra tipos de datos distintos");
        String ab = "a"; // Declaración de primer valor
        StringBuilder abx = new StringBuilder("a"); // Declaración de string builder
        //System.out.println(ab == abx); // No compilada, diferente tipo de datos
        System.out.println(ab.equals(abx)); // Compila pero da false

        // Sobre la clase object
        System.out.println("\n Sobre la clase object");
        int[] array = {1,2,3};
        System.out.println(array); // imprime: 1ssada
        System.out.println(Arrays.toString(array)); // impresión de arreglo

        // String a fondo
        System.out.println("\n String a fondo");
        // No se asigna el valor nuevo a la variable
        String axb = "java"; // Declaración de valor
        axb.toUpperCase(); // Se hacen mayusculas las palabras pero no se guardan en memoria
        System.out.println(axb); // imprime java

        axb = axb.toUpperCase(); // Se guarda el valor en memoria
        System.out.println(axb); // Imprime "JAVA"

        // Concatenación
        axb.concat(" programa"); // concatenación de valor, pero no se guarda en memoria
        System.out.println(axb);

        axb += " programa"; // Se guarda la variable con el resultado
        System.out.println(axb); // Imprime "JAVA programa"

        // String pool
        System.out.println("\n String pool");
        String axpool = "a"; // Declaración de primer valor
        String abpool = "a"; // Reutiliza le mismo objeto del pool
        String stpool = new String("a"); // New crea un objeto fuera del pool

        System.out.println(axpool == abpool); // true
        System.out.println(axpool == stpool); // false
        System.out.println(axpool.equals(stpool)); // true

        // Concatenación String +
        // Se evaluan de izquierda a derecha
        // Se concatena aquello que tenga una String
        // todo null se concatema a ""
        System.out.println("\n Concatenación con +");
        System.out.println(1 + 1 + "a"); // "2a"
        System.out.println("a" + 1 + 1); // "a11"
        String validateNull = null;
        validateNull += "a";
        System.out.println(validateNull); // "nulla"

        // Encadadenar métodos
        System.out.println("\n Encadenar medotos");
        String encadenarS = " java ".trim().toLowerCase().replace('a', 'A');
        System.out.println(encadenarS);

        // Text block
        System.out.println("\n Text blocks");
        String json = """
                {
                    "nombre": "ana"
                }
                """;
        System.out.println(json); // Impresión de text block

        System.out.println("\n Inicio de String Builder");
        System.out.println("Declaración de String Builder");
        StringBuilder sb1 = new StringBuilder("coco");
        StringBuilder sb2 = new StringBuilder(50);
        //StringBuilder sb3 = "123"; // Erorr de compilacion

        System.out.println(sb1); // Impresión de String builder
        System.out.println(sb2); // Impresión de String builder


        System.out.println("\n Wrapper, autoboxing y unboxing");
        Integer ia1 = 5; // autoboxing
        int ia2 = ia1; // unboxing
        Integer iaa2 = ia1 + 10;

        System.out.println("Valor: " + iaa2);




    }
}
