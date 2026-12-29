package comedor;

public class Cola<T> {
    private class Nodo {
        T dato; Nodo sig;
        Nodo(T d) { dato = d; }
    }
    private Nodo frente, fin;

    public void encolar(T d) {
        Nodo n = new Nodo(d);
        if (fin == null) frente = n; else fin.sig = n;
        fin = n;
    }
    public T desencolar() {
        if (frente == null) return null;
        T d = frente.dato;
        frente = frente.sig;
        if (frente == null) fin = null;
        return d;
    }
    public boolean contiene(T d) {
        for (Nodo n = frente; n != null; n = n.sig)
            if (n.dato.equals(d)) return true;
        return false;
    }
}