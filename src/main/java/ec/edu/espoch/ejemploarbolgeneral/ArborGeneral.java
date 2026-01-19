/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.ejemploarbolgeneral;

/**
 *
 * @author anthony
 */
class ArbolGeneral<T extends Comparable<T>> {
    
    private Nodo<T> raiz;
    
    public ArbolGeneral() {
        this.raiz = null;
    }
    
    public Nodo<T> getRaiz() {
        return raiz;
    }                   
    public void insertar(T valor) {
        raiz = insertarRec(raiz, valor);
    }
    
    private Nodo<T> insertarRec(Nodo<T> actual, T valor) {
        if (actual == null) {
            return new Nodo<>(valor);
        }
        
        int comparacion = valor.compareTo(actual.valor);
        
        if (comparacion < 0) {
            actual.izquierdo = insertarRec(actual.izquierdo, valor);
        } else if (comparacion > 0) {
            actual.derecho = insertarRec(actual.derecho, valor);
        }

        return actual;
    }

    public boolean buscar(T valor) {
        return buscarRec(raiz, valor);
    }
    
    private boolean buscarRec(Nodo<T> actual, T valor) {
        if (actual == null) {
            return false;
        }
        
        int comparacion = valor.compareTo(actual.valor);
        
        if (comparacion == 0) {
            return true;
        } else if (comparacion < 0) {
            return buscarRec(actual.izquierdo, valor);
        } else {
            return buscarRec(actual.derecho, valor);
        }
    }

    public void recorridoInorden() {
        recorridoInordenRec(raiz);
        System.out.println();
    }
    
    private void recorridoInordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            recorridoInordenRec(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            recorridoInordenRec(nodo.derecho);
        }
    }

    public void recorridoPreorden() {
        recorridoPreordenRec(raiz);
        System.out.println();
    }
    
    private void recorridoPreordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            recorridoPreordenRec(nodo.izquierdo);
            recorridoPreordenRec(nodo.derecho);
        }
    }
    

    public void recorridoPostorden() {
        recorridoPostordenRec(raiz);
        System.out.println();
    }
    
    private void recorridoPostordenRec(Nodo<T> nodo) {
        if (nodo != null) {
            recorridoPostordenRec(nodo.izquierdo);
            recorridoPostordenRec(nodo.derecho);
            System.out.print(nodo.valor + " ");
        }
    }
}
