package com.uthh.edd.unidad2.listas;

/**
 * Batería de pruebas de listaDoble.
 * Cada prueba imprime la lista en los dos sentidos y revisa que los enlaces sigan bien.
 */
public class Main {

    private static int pruebasOk = 0;
    private static int pruebasTotales = 0;

    public static void main(String[] args) {
        probarInsertarOrdenado();
        probarInsertarEnPosicion();
        probarEliminarPorValor();
        probarEliminarEnPosicion();
        probarEliminarUltimo();

        System.out.println("\n==============================================");
        System.out.println(" Resultado: " + pruebasOk + " de " + pruebasTotales + " pruebas correctas");
        System.out.println("==============================================");
    }

    // ------------------------------------------------------------------

    private static void probarInsertarOrdenado() {
        titulo("insertarOrdenado(dato)");
        listaDoble lista = new listaDoble();

        // desordenados, con un repetido (8), uno menor y uno mayor que todos
        int[] valores = {15, 8, 23, 4, 8, 42, 16, 1, 99};
        for (int v : valores) {
            lista.insertarOrdenado(v);
            System.out.println("insertarOrdenado(" + v + ")");
            mostrar(lista);
        }
        verificar("Quedó ordenada", lista.toString().equals("[1 <-> 4 <-> 8 <-> 8 <-> 15 <-> 16 <-> 23 <-> 42 <-> 99]"));
        verificar("tamanio = 9", lista.getTamanio() == 9);
        verificar("Enlaces correctos", lista.enlacesCorrectos());
    }

    private static void probarInsertarEnPosicion() {
        titulo("insertarEnPosicion(pos, dato)");
        listaDoble lista = new listaDoble();

        System.out.println("insertarEnPosicion(0, 20)  -> lista vacía");
        lista.insertarEnPosicion(0, 20);
        mostrar(lista);

        System.out.println("insertarEnPosicion(0, 10)  -> al inicio");
        lista.insertarEnPosicion(0, 10);
        mostrar(lista);

        System.out.println("insertarEnPosicion(2, 40)  -> al final (pos == tamanio)");
        lista.insertarEnPosicion(2, 40);
        mostrar(lista);

        System.out.println("insertarEnPosicion(2, 30)  -> en medio");
        lista.insertarEnPosicion(2, 30);
        mostrar(lista);

        verificar("Lista = [10, 20, 30, 40]", lista.toString().equals("[10 <-> 20 <-> 30 <-> 40]"));
        verificar("Enlaces correctos", lista.enlacesCorrectos());

        System.out.println("insertarEnPosicion(-1, 5)  -> posición inválida");
        verificar("Rechaza pos = -1", lanzaExcepcion(() -> lista.insertarEnPosicion(-1, 5)));
        System.out.println("insertarEnPosicion(9, 5)   -> posición inválida");
        verificar("Rechaza pos = 9", lanzaExcepcion(() -> lista.insertarEnPosicion(9, 5)));
        verificar("La lista no cambió", lista.getTamanio() == 4);
    }

    private static void probarEliminarPorValor() {
        titulo("eliminarPorValor(x)");
        listaDoble lista = crearLista(5, 10, 15, 20, 25);
        mostrar(lista);

        System.out.println("eliminarPorValor(15) -> en medio");
        verificar("Regresa true", lista.eliminarPorValor(15));
        mostrar(lista);

        System.out.println("eliminarPorValor(5)  -> la cabeza");
        verificar("Regresa true", lista.eliminarPorValor(5));
        mostrar(lista);

        System.out.println("eliminarPorValor(25) -> la cola");
        verificar("Regresa true", lista.eliminarPorValor(25));
        mostrar(lista);

        System.out.println("eliminarPorValor(99) -> no existe");
        verificar("Regresa false", !lista.eliminarPorValor(99));

        verificar("Lista = [10, 20]", lista.toString().equals("[10 <-> 20]"));
        verificar("Enlaces correctos", lista.enlacesCorrectos());

        System.out.println("eliminarPorValor en lista de un elemento y en lista vacía");
        listaDoble unica = crearLista(7);
        verificar("Quita el único nodo", unica.eliminarPorValor(7) && unica.estaVacia());
        verificar("Vacía: regresa false", !unica.eliminarPorValor(7));
        verificar("Enlaces correctos (vacía)", unica.enlacesCorrectos());
    }

    private static void probarEliminarEnPosicion() {
        titulo("eliminarEnPosicion(pos)");
        listaDoble lista = crearLista(100, 200, 300, 400, 500, 600);
        mostrar(lista);

        System.out.println("eliminarEnPosicion(3) -> en medio (camina desde la cola)");
        verificar("Regresa 400", lista.eliminarEnPosicion(3) == 400);
        mostrar(lista);

        System.out.println("eliminarEnPosicion(1) -> en medio (camina desde la cabeza)");
        verificar("Regresa 200", lista.eliminarEnPosicion(1) == 200);
        mostrar(lista);

        System.out.println("eliminarEnPosicion(0) -> la cabeza");
        verificar("Regresa 100", lista.eliminarEnPosicion(0) == 100);
        mostrar(lista);

        System.out.println("eliminarEnPosicion(tamanio-1) -> la cola");
        verificar("Regresa 600", lista.eliminarEnPosicion(lista.getTamanio() - 1) == 600);
        mostrar(lista);

        verificar("Lista = [300, 500]", lista.toString().equals("[300 <-> 500]"));
        verificar("Enlaces correctos", lista.enlacesCorrectos());

        System.out.println("eliminarEnPosicion(-1) y eliminarEnPosicion(2) -> inválidas");
        verificar("Rechaza pos = -1", lanzaExcepcion(() -> lista.eliminarEnPosicion(-1)));
        verificar("Rechaza pos = tamanio", lanzaExcepcion(() -> lista.eliminarEnPosicion(2)));

        listaDoble vacia = new listaDoble();
        verificar("Rechaza en lista vacía", lanzaExcepcion(() -> vacia.eliminarEnPosicion(0)));
    }

    private static void probarEliminarUltimo() {
        titulo("eliminarUltimo()");
        listaDoble lista = crearLista(1, 2, 3);
        mostrar(lista);

        for (int i = 1; i <= 3; i++) {
            System.out.println("eliminarUltimo()");
            verificar("Regresa true", lista.eliminarUltimo());
            verificar("Enlaces correctos", lista.enlacesCorrectos());
            mostrar(lista);
        }

        System.out.println("eliminarUltimo() con la lista vacía");
        verificar("Regresa false", !lista.eliminarUltimo());
        verificar("tamanio = 0", lista.getTamanio() == 0);

        System.out.println("Después de vaciarla se puede volver a usar:");
        lista.insertarOrdenado(9);
        lista.insertarOrdenado(3);
        mostrar(lista);
        verificar("Enlaces correctos", lista.enlacesCorrectos());
    }

    // ------------------------------------------------------------------
    // Utilidades para las pruebas
    // ------------------------------------------------------------------

    private static listaDoble crearLista(int... valores) {
        listaDoble lista = new listaDoble();
        for (int v : valores) {
            lista.insertarAlFinal(v);
        }
        return lista;
    }

    private static void mostrar(listaDoble lista) {
        lista.imprimirAdelante();
        lista.imprimirAtras();
        System.out.println("tamanio = " + lista.getTamanio() + "\n");
    }

    private static void titulo(String texto) {
        System.out.println("\n==============================================");
        System.out.println(" Prueba: " + texto);
        System.out.println("==============================================");
    }

    private static void verificar(String descripcion, boolean ok) {
        pruebasTotales++;
        if (ok) {
            pruebasOk++;
        }
        System.out.println((ok ? "  [OK]    " : "  [FALLA] ") + descripcion);
    }

    private static boolean lanzaExcepcion(Runnable accion) {
        try {
            accion.run();
            return false;
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Mensaje: " + e.getMessage());
            return true;
        }
    }
}
