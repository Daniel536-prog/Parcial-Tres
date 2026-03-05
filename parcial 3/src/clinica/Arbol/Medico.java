package clinica.Arbol;

/**
 * Representa un médico dentro del sistema.
 */
public class Medico {
    private int codigo;
    private String nombre;
    private String especialidad;
    private String turno;
    private int pacientesAtendidos;

    /** Nodo del árbol (BST) incrustado para evitar usar colecciones. */
    Medico izquierda;
    Medico derecha;

    /**
     * Establece el código del médico (uso interno del paquete para operaciones del BST).
     * @param codigo nuevo código
     */
    void setCodigo(int codigo) { this.codigo = codigo; }
    /**
     * Establece el nombre del médico (uso interno del paquete).
     * @param nombre nuevo nombre
     */
    void setNombre(String nombre) { this.nombre = nombre; }
    /**
     * Establece la especialidad (uso interno del paquete).
     * @param especialidad nueva especialidad
     */
    void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    /**
     * Establece el turno (uso interno del paquete).
     * @param turno nuevo turno
     */
    void setTurno(String turno) { this.turno = turno; }
    /**
     * Establece el número de pacientes atendidos (uso interno del paquete).
     * @param pacientesAtendidos nuevo valor
     */
    void setPacientesAtendidos(int pacientesAtendidos) { this.pacientesAtendidos = pacientesAtendidos; }

    /**
     * Crea un médico.
     * @param codigo Código identificador (clave del BST)
     * @param nombre Nombre del médico
     * @param especialidad Especialidad médica
     * @param turno Turno de atención
     * @param pacientesAtendidos Pacientes atendidos históricamente
     */
    public Medico(int codigo, String nombre, String especialidad, String turno, int pacientesAtendidos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.turno = turno;
        this.pacientesAtendidos = pacientesAtendidos;
        this.izquierda = null;
        this.derecha = null;
    }

    /**
     * @return Código del médico
     */
    public int getCodigo() { return codigo; }
    /**
     * @return Nombre del médico
     */
    public String getNombre() { return nombre; }
    /**
     * @return Especialidad del médico
     */
    public String getEspecialidad() { return especialidad; }
    /**
     * @return Turno del médico
     */
    public String getTurno() { return turno; }
    /**
     * @return Conteo de pacientes atendidos
     */
    public int getPacientesAtendidos() { return pacientesAtendidos; }

    /**
     * Representación textual del médico.
     * @return cadena con código y nombre
     */
    @Override
    public String toString() {
        return codigo + ": " + nombre + " - " + especialidad + " (" + turno + ")";
    }
}
