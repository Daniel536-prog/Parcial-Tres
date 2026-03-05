package clinica.Pila;

import java.time.LocalDate;

/**
 * Representa un diagnóstico médico realizado a un paciente.
 */
public class Diagnostico {
    private LocalDate fecha;
    private String diagnostico;
    private String medicamento;
    private String medico;

    /**
     * Crea un nuevo diagnóstico.
     * @param fecha Fecha del diagnóstico
     * @param diagnostico Descripción del diagnóstico
     * @param medicamento Medicamento prescrito
     * @param medico Nombre del médico responsable
     */
    public Diagnostico(LocalDate fecha, String diagnostico, String medicamento, String medico) {
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.medicamento = medicamento;
        this.medico = medico;
    }

    /**
     * @return Fecha del diagnóstico
     */
    public LocalDate getFecha() { return fecha; }
    /**
     * @return Texto del diagnóstico
     */
    public String getDiagnostico() { return diagnostico; }
    /**
     * @return Medicamento prescrito
     */
    public String getMedicamento() { return medicamento; }
    /**
     * @return Médico responsable
     */
    public String getMedico() { return medico; }

    /**
     * Representación de un diagnóstico en texto.
     * @return Cadena con fecha y diagnóstico
     */
    @Override
    public String toString() {
        return fecha + ": " + diagnostico + " (" + medicamento + ", " + medico + ")";
    }
}
