# Lista doblemente ligada – Estructura de Datos (Unidad 2)

Implementación completa de `listaDoble` con los métodos que tenía `ListaLigada`, adaptados a doble enlace (`anterior` y `siguiente`) y usando `cabeza` y `cola`.

## Archivos

| Archivo | Qué contiene |
|---|---|
| `src/com/uthh/edd/unidad2/listas/nodoD.java` | Nodo con `dato`, `anterior` y `siguiente` |
| `src/com/uthh/edd/unidad2/listas/listaDoble.java` | La lista completa y comentada |
| `src/com/uthh/edd/unidad2/listas/Main.java` | Batería de pruebas de todos los métodos nuevos |
| `evidencia/` | Salida de la consola (texto y capturas) |

## Métodos nuevos

| Método | Retorno | Casos cubiertos |
|---|---|---|
| `insertarEnPosicion(int pos, int dato)` | `void` | vacía, inicio, final (`pos == tamanio`), en medio, posición inválida |
| `eliminarPorValor(int x)` | `boolean` | cabeza, cola, en medio, único nodo, no existe, lista vacía |
| `eliminarEnPosicion(int pos)` | `int` | cabeza, cola, en medio, posición inválida, lista vacía |
| `eliminarUltimo()` | `boolean` | varios nodos, un nodo, lista vacía |
| `insertarOrdenado(int dato)` | `void` | vacía, menor que la cabeza, mayor o igual que la cola, en medio, repetidos |

Nombres corregidos respecto a `ListaLigada`: `instarEnPosicion` → `insertarEnPosicion` y `elimiarPorValor` → `eliminarPorValor`.

## Validación de posiciones

- `eliminarEnPosicion`: válido de `0` a `tamanio - 1`.
- `insertarEnPosicion`: válido de `0` a `tamanio` (insertar en `tamanio` es agregar al final).

Fuera de rango se lanza `IndexOutOfBoundsException` con un mensaje claro, antes de tocar cualquier nodo, así que nunca se llega a un `NullPointerException` ni se modifica la lista.

## Cómo ejecutarlo

En NetBeans: copiar las tres clases al paquete `com.uthh.edd.unidad2.listas` y correr `Main`.

Desde terminal, en la carpeta del repositorio:

```
javac -encoding UTF-8 -d build src/com/uthh/edd/unidad2/listas/*.java
java -cp build com.uthh.edd.unidad2.listas.Main
```

Resultado esperado: `35 de 35 pruebas correctas`.
