package clinica.Cola;

import java.time.LocalDate;

import clinica.Pila.Diagnostico;
import clinica.Pila.PilaHistorial;

/**
 * Representa un paciente dentro del sistema de la Clínica VidasPlus.
 */
public class Paciente {
    private String documento;
    private String nombre;
    private LocalDate fechaIngreso;
    private int triage; // 1-5
    private String motivo;
    /** Historial clínico propio del paciente (pila enlazada). */
    private PilaHistorial historial;

    /**
     * Crea un nuevo paciente.
     * @param documento Documento de identidad del paciente
     * @param nombre Nombre completo
     * @param fechaIngreso Fecha de ingreso a la clínica
     * @param triage Nivel de triage (1-5)
     * @param motivo Motivo de consulta
     */
    public Paciente(String documento, String nombre, LocalDate fechaIngreso, int triage, String motivo) {
        this.documento = documento;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.triage = triage;
        this.motivo = motivo;
        this.historial = new PilaHistorial();
    }

    /**
     * @return Documento de identidad
     */
    public String getDocumento() { return documento; }
    /**
     * @return Nombre del paciente
     */
    public String getNombre() { return nombre; }
    /**
     * @return Fecha de ingreso
     */
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    /**
     * @return Nivel de triage
     */
    public int getTriage() { return triage; }
    /**
     * @return Motivo de consulta
     */
    public String getMotivo() { return motivo; }
    /**
     * @return Pila de historial clínica del paciente
     */
    public PilaHistorial getHistorial() { return historial; }

    /**
     * Añade un diagnóstico al historial del paciente (push en su pila).
     * @param d Diagnóstico a agregar
     */
    public void agregarDiagnostico(Diagnostico d) { this.historial.push(d); }

    /**
     * Devuelve una representación corta del paciente.
     * @return Cadena con nombre y documento
     */
    @Override
    public String toString() {
        return nombre + " (" + documento + ")";
    }
}
