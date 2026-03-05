package clinica.Pila;

/**
 * Nodo de una pila enlazada para diagnósticos.
 */
public class NodoDiagnostico {
    Diagnostico dato;
    NodoDiagnostico siguiente;

    /**
     * Crea un nodo para un diagnóstico.
     * @param dato Diagnóstico a almacenar
     */
    public NodoDiagnostico(Diagnostico dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
