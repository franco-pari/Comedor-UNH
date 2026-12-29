
package comedor;
 
/** Pila LIFO enlazada: permite deshacer la última atención. */
public class Pila<T> {
    private class Nodo {
        T dato; Nodo sig;
        Nodo(T d, Nodo s) { dato = d; sig = s; }
    }
    private Nodo cima;
 
    public void apilar(T d) { cima = new Nodo(d, cima); }
    public T desapilar() {
        if (cima == null) return null;
        T d = cima.dato;
        cima = cima.sig;
        return d;
    }
}
 