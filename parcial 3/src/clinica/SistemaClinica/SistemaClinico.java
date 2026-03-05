package clinica.SistemaClinica;

import java.time.LocalDate;

import clinica.Arbol.BST_Medicos;
import clinica.Arbol.Medico;
import clinica.Cola.ColaPacientes;
import clinica.Cola.Paciente;
import clinica.Pila.Diagnostico;

/**
 * Clase principal que integra los módulos de la Clínica VidasPlus y ejecuta una
 * simulación completa de uso de las estructuras implementadas (Cola, Pila, BST).
 */
public class SistemaClinico {

    /**
     * Método principal de ejecución del sistema.
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // ============ Módulo C: Árbol BST de Médicos ============
        BST_Medicos bst = new BST_Medicos();
        // Insertar 8 médicos
        bst.insertar(new Medico(50, "Ana Torres", "Pediatría", "Mañana", 120));
        bst.insertar(new Medico(30, "Carlos Pérez", "Cardiología", "Tarde", 200));
        bst.insertar(new Medico(70, "Laura Gómez", "Dermatología", "Noche", 80));
        bst.insertar(new Medico(20, "Miguel Ríos", "Neurología", "Mañana", 150));
        bst.insertar(new Medico(40, "Sofía Díaz", "Oncología", "Tarde", 95));
        bst.insertar(new Medico(60, "Julián Mora", "Ortopedia", "Noche", 110));
        bst.insertar(new Medico(80, "Paula Ruiz", "Ginecología", "Mañana", 170));
        bst.insertar(new Medico(35, "Diego León", "Medicina Interna", "Noche", 60));

        System.out.println("=== BST de Médicos (Recorridos y Altura - Antes de eliminar) ===");
        System.out.print("InOrden: "); bst.inOrden(); System.out.println();
        System.out.print("PreOrden: "); bst.preOrden(); System.out.println();
        System.out.print("PostOrden: "); bst.postOrden(); System.out.println();
        System.out.println("Altura: " + bst.altura());

        // ============ Módulo A: Cola de Pacientes ============
        ColaPacientes cola = new ColaPacientes();
        cola.enqueue(new Paciente("1001", "Juan López", LocalDate.of(2026, 3, 1), 2, "Dolor torácico"));
        cola.enqueue(new Paciente("1002", "María Vega", LocalDate.of(2026, 3, 2), 3, "Fiebre alta"));
        cola.enqueue(new Paciente("1003", "Pedro Díaz", LocalDate.of(2026, 3, 2), 1, "Trauma"));
        cola.enqueue(new Paciente("1004", "Lucía Rey", LocalDate.of(2026, 3, 3), 4, "Dolor abdominal"));
        cola.enqueue(new Paciente("1005", "Andrés Gil", LocalDate.of(2026, 3, 3), 5, "Chequeo"));
        cola.enqueue(new Paciente("1006", "Elena Suárez", LocalDate.of(2026, 3, 4), 2, "Gripe"));

        System.out.println("\n=== Cola de Pacientes (inicio) ===");
        cola.mostrarCola();

        // Atender (dequeue) a los 3 primeros pacientes e imprimir sus nombres
        System.out.println("\n=== Atendiendo 3 pacientes ===");
        Paciente p1 = cola.dequeue();
        Paciente p2 = cola.dequeue();
        Paciente p3 = cola.dequeue();
        System.out.println("Atendido: " + (p1 != null ? p1.getNombre() : "Ninguno"));
        System.out.println("Atendido: " + (p2 != null ? p2.getNombre() : "Ninguno"));
        System.out.println("Atendido: " + (p3 != null ? p3.getNombre() : "Ninguno"));

        // A un paciente atendido, agregar 4 diagnósticos a su Pila de Historial
        Paciente pacienteConHistorial = p2 != null ? p2 : p1; // elegir alguno atendido
        if (pacienteConHistorial != null) {
            System.out.println("\n=== Historial clínico para: " + pacienteConHistorial.getNombre() + " ===");
            pacienteConHistorial.agregarDiagnostico(new Diagnostico(LocalDate.of(2026, 3, 2), "Gripe estacional", "Oseltamivir", "Dr. Pérez"));
            pacienteConHistorial.agregarDiagnostico(new Diagnostico(LocalDate.of(2026, 3, 3), "Faringitis", "Ibuprofeno", "Dra. Gómez"));
            pacienteConHistorial.agregarDiagnostico(new Diagnostico(LocalDate.of(2026, 3, 4), "Mejoría clínica", "Reposo", "Dr. Ríos"));
            pacienteConHistorial.agregarDiagnostico(new Diagnostico(LocalDate.of(2026, 3, 5), "Alta médica", "-", "Dra. Díaz"));
            pacienteConHistorial.getHistorial().mostrarHistorial();
            System.out.println("Peek: " + (pacienteConHistorial.getHistorial().peek() != null ? pacienteConHistorial.getHistorial().peek().getDiagnostico() : "N/A"));
        }

        // Mostrar cola restante
        System.out.println("\n=== Cola de Pacientes (restante) ===");
        cola.mostrarCola();

        // ============ Operaciones de búsqueda en el BST ============
        System.out.println("\n=== Búsquedas en BST ===");
        Medico b1 = bst.buscar(40); // éxito
        Medico b2 = bst.buscar(99); // falla
        System.out.println("Buscar 40: " + (b1 != null ? b1.getNombre() : "No encontrado"));
        System.out.println("Buscar 99: " + (b2 != null ? b2.getNombre() : "No encontrado"));

        // ============ Eliminaciones en BST (3 casos) ============
        // Caso 1: eliminar nodo con un hijo -> 40 tiene un solo hijo (35) en el árbol inicial
        bst.eliminar(40);
        // Caso 2: eliminar hoja -> ahora 35 queda como hoja (hijo de 30)
        bst.eliminar(35);
        // Caso 3: eliminar con dos hijos -> 70 tiene dos hijos (60 y 80)
        bst.eliminar(70);
        // Bonificación: eliminar al médico más productivo
        bst.eliminarMedicoMasProductivo();

        System.out.println("\n=== BST de Médicos (Recorridos y Altura - Después de eliminar) ===");
        System.out.print("InOrden: "); bst.inOrden(); System.out.println();
        System.out.print("PreOrden: "); bst.preOrden(); System.out.println();
        System.out.print("PostOrden: "); bst.postOrden(); System.out.println();
        System.out.println("Altura: " + bst.altura());

        // Mostrar estado final de la cola
        System.out.println("\n=== Dequeue final de la cola restante ===");
        while (!cola.isEmpty()) {
            Paciente p = cola.dequeue();
            System.out.println("Atendido: " + (p != null ? p.getNombre() : "Ninguno"));
        }

        /*
         Análisis de Complejidad Temporal (Big O):
         - Cola (enqueue O(1), dequeue O(1), peek O(1), isEmpty O(1), tamaño O(1), mostrarCola O(n))
           Justificación: Se mantiene puntero a primero y último; inserción y extracción ajustan referencias constantes.
         - Búsqueda en BST:
           * Peor caso: O(n) cuando el árbol está degenerado (p.ej., inserciones ordenadas).
           * Caso promedio: O(log n) asumiendo árbol balanceado estadísticamente.
        */
    }
}
