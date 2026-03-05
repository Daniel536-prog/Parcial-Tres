package clinica.Cola;

/**
 * Implementación de una cola de pacientes utilizando nodos enlazados manualmente.
 */
public class ColaPacientes {
    private NodoPaciente primero;
    private NodoPaciente ultimo;
    private int tamanio;

    /**
     * Crea una cola vacía.
     */
    public ColaPacientes() {
        this.primero = null;
        this.ultimo = null;
        this.tamanio = 0;
    }

    /**
     * Inserta un paciente al final de la cola. O(1)
     * @param paciente Paciente a encolar
     */
    public void enqueue(Paciente paciente) {
        NodoPaciente nuevo = new NodoPaciente(paciente);
        if (ultimo == null) {
            primero = ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamanio++;
    }

    /**
     * Retira y devuelve el paciente al frente de la cola. O(1)
     * @return Paciente al frente o null si está vacía
     */
    public Paciente dequeue() {
        if (primero == null) return null;
        Paciente p = primero.dato;
        primero = primero.siguiente;
        if (primero == null) {
            ultimo = null;
        }
        tamanio--;
        return p;
    }

    /**
     * Devuelve el paciente al frente sin retirarlo. O(1)
     * @return Paciente al frente o null si está vacía
     */
    public Paciente peek() {
        return primero != null ? primero.dato : null;
    }

    /**
     * Verifica si la cola está vacía. O(1)
     * @return true si no hay elementos
     */
    public boolean isEmpty() {
        return primero == null;
    }

    /**
     * Obtiene el número de elementos en la cola. O(1)
     * @return tamaño de la cola
     */
    public int tamanio() {
        return tamanio;
    }

    /**
     * Muestra los elementos de la cola desde el frente hasta el final. O(n)
     */
    public void mostrarCola() {
        NodoPaciente actual = primero;
        if (actual == null) {
            System.out.println("[Cola vacía]");
            return;
        }
        StringBuilder sb = new StringBuilder();
        while (actual != null) {
            sb.append(actual.dato.getNombre()).append(" -> ");
            actual = actual.siguiente;
        }
        sb.append("null");
        System.out.println(sb.toString());
    }
}
