package com.uthh.edd.unidad2.listas;

/**
 * Nodo para la lista doble.
 * Además del dato, guarda la referencia al nodo de atrás y al de adelante.
 */
public class nodoD {

    private int dato;
    private nodoD anterior;
    private nodoD siguiente;

    // Nodo suelto: todavía no está conectado con nadie
    public nodoD(int dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public nodoD getAnterior() {
        return anterior;
    }

    public void setAnterior(nodoD anterior) {
        this.anterior = anterior;
    }

    public nodoD getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoD siguiente) {
        this.siguiente = siguiente;
    }
}
