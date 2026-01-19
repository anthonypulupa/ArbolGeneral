/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.ejemploarbolgeneral;

/**
 *
 * @author anthony
 */
public class EjemploArbolGeneral {
    public static void main(String[] args) {
        // Ejemplo con Integers
        System.out.println("=== Árbol de Enteros ===");
        ArbolGeneral<Integer> arbolEnteros = new ArbolGeneral<>();
        arbolEnteros.insertar(50);
        arbolEnteros.insertar(30);
        arbolEnteros.insertar(70);
        arbolEnteros.insertar(20);
        arbolEnteros.insertar(40);
        arbolEnteros.insertar(60);
        arbolEnteros.insertar(80);
        
        System.out.print("Inorden: ");
        arbolEnteros.recorridoInorden();
        System.out.print("Preorden: ");
        arbolEnteros.recorridoPreorden();
        System.out.print("Postorden: ");
        arbolEnteros.recorridoPostorden();

        System.out.println("\n=== Árbol de Strings ===");
        ArbolGeneral<String> arbolStrings = new ArbolGeneral<>();
        arbolStrings.insertar("manzana");
        arbolStrings.insertar("banana");
        arbolStrings.insertar("pera");
        arbolStrings.insertar("uva");
        arbolStrings.insertar("cereza");
        
        System.out.print("Inorden: ");
        arbolStrings.recorridoInorden();

        System.out.println("\n=== Árbol de Doubles ===");
        ArbolGeneral<Double> arbolDoubles = new ArbolGeneral<>();
        arbolDoubles.insertar(5.5);
        arbolDoubles.insertar(2.3);
        arbolDoubles.insertar(8.7);
        arbolDoubles.insertar(1.1);
        arbolDoubles.insertar(9.9);
        
        System.out.print("Inorden: ");
        arbolDoubles.recorridoInorden();
    }
}
