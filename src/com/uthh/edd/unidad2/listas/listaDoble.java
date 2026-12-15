package com.uthh.edd.unidad2.listas;

/**
 * Lista doblemente ligada de enteros.
 *
 * cabeza = primer nodo, cola = último nodo.
 * Regla que se cumple siempre:
 *   - lista vacía:      cabeza == null y cola == null
 *   - un solo elemento: cabeza == cola
 *   - cabeza.anterior == null y cola.siguiente == null
 */
public class listaDoble {

    private nodoD cabeza;
    private nodoD cola;
    private int tamanio;

    public listaDoble() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    // ------------------------------------------------------------------
    // Métodos que ya teníamos
    // ------------------------------------------------------------------

    public void insertarAlInicio(int dato) {
        nodoD nuevo = new nodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;          // con un solo nodo, cabeza y cola son el mismo
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    public void insertarAlFinal(int dato) {
        nodoD nuevo = new nodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            // gracias a cola no hay que recorrer la lista
            nuevo.setAnterior(cola);
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamanio++;
    }

    public boolean eliminarPrimero() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {      // era el único nodo
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);   // soltamos el nodo viejo
        }
        tamanio--;
        return true;
    }

    /** Regresa la posición del primer nodo con ese valor, o -1 si no está. */
    public int buscar(int x) {
        nodoD actual = cabeza;
        int pos = 0;

        while (actual != null) {
            if (actual.getDato() == x) {
                return pos;
            }
            actual = actual.getSiguiente();
            pos++;
        }
        return -1;
    }

    // ------------------------------------------------------------------
    // Métodos nuevos (los que faltaban respecto a ListaLigada)
    // ------------------------------------------------------------------

    /**
     * Inserta el dato para que quede en la posición pos.
     * Posiciones válidas: 0 .. tamanio  (pos == tamanio significa "al final").
     */
    public void insertarEnPosicion(int pos, int dato) {
        if (pos < 0 || pos > tamanio) {
            throw new IndexOutOfBoundsException("Posición " + pos + " fuera de rango (0 a " + tamanio + ")");
        }

        // Los extremos ya los resuelven los otros métodos (y ahí se mueven cabeza/cola)
        if (pos == 0) {
            insertarAlInicio(dato);
            return;
        }
        if (pos == tamanio) {
            insertarAlFinal(dato);
            return;
        }

        // Caso en medio: el nuevo va entre "antes" y "despues"
        nodoD despues = obtenerNodo(pos);
        nodoD antes = despues.getAnterior();
        nodoD nuevo = new nodoD(dato);

        // primero conectamos el nuevo, luego lo metemos en la cadena
        nuevo.setAnterior(antes);
        nuevo.setSiguiente(despues);
        antes.setSiguiente(nuevo);
        despues.setAnterior(nuevo);

        tamanio++;
    }

    /**
     * Elimina el primer nodo que tenga el valor x.
     * Regresa true si lo encontró y lo quitó.
     */
    public boolean eliminarPorValor(int x) {
        nodoD actual = cabeza;

        while (actual != null && actual.getDato() != x) {
            actual = actual.getSiguiente();
        }

        if (actual == null) {      // no estaba (o la lista está vacía)
            return false;
        }

        desconectar(actual);
        return true;
    }

    /**
     * Elimina el nodo de la posición pos y regresa el dato que tenía.
     * Posiciones válidas: 0 .. tamanio-1
     */
    public int eliminarEnPosicion(int pos) {
        if (pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException("Posición " + pos + " fuera de rango (0 a " + (tamanio - 1) + ")");
        }

        nodoD aBorrar = obtenerNodo(pos);
        int dato = aBorrar.getDato();
        desconectar(aBorrar);
        return dato;
    }

    /** Quita el último nodo. Regresa false si la lista estaba vacía. */
    public boolean eliminarUltimo() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {      // era el único nodo
            cabeza = null;
            cola = null;
        } else {
            // con anterior llegamos al penúltimo directo, sin recorrer
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }
        tamanio--;
        return true;
    }

    /**
     * Inserta el dato respetando el orden ascendente.
     * Precondición: la lista ya está ordenada (solo se llena con este método).
     * Si hay repetidos, el nuevo queda después de los iguales.
     */
    public void insertarOrdenado(int dato) {
        // Caso 1 y 2: lista vacía o el dato es menor que la cabeza -> va al inicio
        if (estaVacia() || dato < cabeza.getDato()) {
            insertarAlInicio(dato);
            return;
        }

        // Caso 3: mayor o igual que la cola -> va al final (no hace falta recorrer)
        if (dato >= cola.getDato()) {
            insertarAlFinal(dato);
            return;
        }

        // Caso 4: va en medio. Buscamos el primer nodo mayor que el dato;
        // como ya descartamos el caso 3, ese nodo siempre existe.
        nodoD despues = cabeza;
        while (despues.getDato() <= dato) {
            despues = despues.getSiguiente();
        }
        nodoD antes = despues.getAnterior();   // nunca es null: descartamos el caso 2

        nodoD nuevo = new nodoD(dato);
        nuevo.setAnterior(antes);
        nuevo.setSiguiente(despues);
        antes.setSiguiente(nuevo);
        despues.setAnterior(nuevo);

        tamanio++;   // solo aquí; en los otros casos lo hacen insertarAlInicio/AlFinal
    }

    // ------------------------------------------------------------------
    // Impresión
    // ------------------------------------------------------------------

    public void imprimirAdelante() {
        System.out.println("cabeza -> cola: " + this);
    }

    public void imprimirAtras() {
        StringBuilder sb = new StringBuilder("[");
        nodoD actual = cola;
        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getAnterior() != null) {
                sb.append(" <-> ");
            }
            actual = actual.getAnterior();
        }
        sb.append("]");
        System.out.println("cola -> cabeza: " + sb);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        nodoD actual = cabeza;
        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSiguiente() != null) {
                sb.append(" <-> ");
            }
            actual = actual.getSiguiente();
        }
        sb.append("]");
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // Auxiliares privados
    // ------------------------------------------------------------------

    /**
     * Regresa el nodo en la posición pos (ya validada).
     * Si está en la mitad de atrás, camina desde la cola: es la ventaja de tener anterior.
     */
    private nodoD obtenerNodo(int pos) {
        nodoD actual;
        if (pos < tamanio / 2) {
            actual = cabeza;
            for (int i = 0; i < pos; i++) {
                actual = actual.getSiguiente();
            }
        } else {
            actual = cola;
            for (int i = tamanio - 1; i > pos; i--) {
                actual = actual.getAnterior();
            }
        }
        return actual;
    }

    /**
     * Saca un nodo de la lista uniendo a sus vecinos entre sí.
     * Cubre los 4 casos: único nodo, cabeza, cola y en medio.
     */
    private void desconectar(nodoD nodo) {
        nodoD antes = nodo.getAnterior();
        nodoD despues = nodo.getSiguiente();

        if (antes == null) {       // era la cabeza
            cabeza = despues;
        } else {
            antes.setSiguiente(despues);
        }

        if (despues == null) {     // era la cola
            cola = antes;
        } else {
            despues.setAnterior(antes);
        }

        // limpiamos sus enlaces para que no quede apuntando a la lista
        nodo.setAnterior(null);
        nodo.setSiguiente(null);
        tamanio--;
    }

    /**
     * Revisa que los enlaces estén bien en ambos sentidos y que tamanio cuadre.
     * Solo se usa en las pruebas del Main.
     */
    public boolean enlacesCorrectos() {
        if (estaVacia()) {
            return cola == null && tamanio == 0;
        }
        if (cabeza.getAnterior() != null || cola.getSiguiente() != null) {
            return false;
        }

        int contados = 0;
        nodoD actual = cabeza;
        nodoD previo = null;
        while (actual != null) {
            if (actual.getAnterior() != previo) {
                return false;      // el enlace hacia atrás no coincide
            }
            previo = actual;
            actual = actual.getSiguiente();
            contados++;
        }
        return previo == cola && contados == tamanio;
    }
}
