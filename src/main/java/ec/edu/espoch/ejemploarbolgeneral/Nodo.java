/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.ejemploarbolgeneral;

/**
 *
 * @author anthony
 */
public class Nodo<T extends Comparable<T>> {
    
    public T valor;
    public Nodo<T> izquierdo;
    public Nodo<T> derecho;
    
    public Nodo(T valor) {
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
    }
}
