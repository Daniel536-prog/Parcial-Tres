package clinica.Pila;

/**
 * Implementación de una pila (stack) de diagnósticos utilizando nodos enlazados.
 */
public class PilaHistorial {
    private NodoDiagnostico tope;

    /**
     * Crea una pila vacía.
     */
    public PilaHistorial() {
        this.tope = null;
    }

    /**
     * Inserta un diagnóstico en el tope de la pila. O(1)
     * @param d Diagnóstico a apilar
     */
    public void push(Diagnostico d) {
        NodoDiagnostico nuevo = new NodoDiagnostico(d);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    /**
     * Retira y devuelve el diagnóstico en el tope. O(1)
     * @return Diagnóstico en el tope o null si la pila está vacía
     */
    public Diagnostico pop() {
        if (tope == null) return null;
        Diagnostico d = tope.dato;
        tope = tope.siguiente;
        return d;
    }

    /**
     * Devuelve el diagnóstico en el tope sin retirarlo. O(1)
     * @return Diagnóstico en el tope o null si está vacía
     */
    public Diagnostico peek() {
        return tope != null ? tope.dato : null;
    }

    /**
     * Verifica si la pila está vacía. O(1)
     * @return true si no hay elementos
     */
    public boolean isEmpty() {
        return tope == null;
    }

    /**
     * Muestra el historial desde el tope hacia abajo. O(n)
     */
    public void mostrarHistorial() {
        if (tope == null) {
            System.out.println("[Historial vacío]");
            return;
        }
        NodoDiagnostico actual = tope;
        while (actual != null) {
            System.out.println("- " + actual.dato);
            actual = actual.siguiente;
        }
    }
}
