🏥 Sistema de Gestión Hospitalaria - Clínica VidasPlus

Este proyecto es una solución integral para la gestión operativa de la Clínica VidasPlus (Sede Yopal), desarrollado como parte del tercer corte de la asignatura Estructuras de Datos (IF0135)**.

📋 Descripción del Proyecto
El sistema implementa de forma manual (sin usar `java.util`) las estructuras necesarias para el flujo de un hospital real:
1. Módulo de Urgencias: Gestión de turnos mediante una Cola.
2. Módulo de Historial: Registro de diagnósticos mediante una Pila.
3. Directorio Médico: Organización jerárquica mediante un Árbol Binario de Búsqueda (BST).

---

 🏗️ Estructura de Paquetes
El proyecto sigue una arquitectura modular para asegurar la limpieza del código:

-`clinica.Arbol`: Lógica del BST y entidad `Medico`.
-`clinica.Cola`: Lógica de la Cola, `NodoPaciente` y entidad `Paciente`.
- `clinica.Pila`: Lógica de la Pila, `NodoDiagnostico` y entidad `Diagnostico`.
-`clinica.SistemaClinica`: Clase principal `SistemaClinico.java` para la ejecución.

---

 📊 Análisis de Complejidad (Big O)
| Estructura | Algoritmo | Complejidad | Justificación Técnica |
| :--- | :--- | :--- | :--- |
| Cola (FIFO) | `enqueue` / `dequeue` | O(1) | Uso de punteros `primero` y `ultimo`. |
| Pila (LIFO) | `push` / `pop` | O(1) | Inserción y extracción directa en el `tope`. |
| BST | `buscar` / `insertar` | O(log n) | Búsqueda binaria por código de médico. |

---

🚀 Instrucciones de Uso
1. Clone el repositorio: `git clone [URL_DE_TU_REPOSITORIO]`
2. Abra el proyecto en su IDE (VS Code / IntelliJ).
3. Diríjase a `src/clinica/SistemaClinica/SistemaClinico.java`.
4. Ejecute el método `main` para observar la simulación completa que incluye:
    * Registro de 6 pacientes y atención de los 3 primeros.
    * Creación de historial clínico con 4 diagnósticos.
    * Gestión de 8 médicos con pruebas de eliminación de nodos.

---

 🛠️ Tecnologías Usadas
* Lenguaje: Java 17+
* Documentación: Javadoc estándar (`@param`, `@return`).
* Entorno: VS Code.

> "Organizar los datos es, en el fondo, darle orden al caos del mundo; cada nodo es un latido de lógica en el corazón de la clínica."

---
**Estudiante:** [TU NOMBRE AQUÍ]  
**Sede:** Yopal, Casanare  
**Docente:** Ing. Silva
