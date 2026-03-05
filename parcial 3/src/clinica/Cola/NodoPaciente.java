package clinica.Cola;

/**
 * Nodo de una lista enlazada simple para la cola de pacientes.
 */
public class NodoPaciente {
    Paciente dato;
    NodoPaciente siguiente;

    /**
     * Crea un nodo para un paciente.
     * @param dato Paciente a almacenar en el nodo
     */
    public NodoPaciente(Paciente dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
