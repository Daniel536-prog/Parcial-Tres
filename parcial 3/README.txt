Proyecto: Clínica VidasPlus - Estructuras de Datos sin java.util

Estructuras implementadas:
- Cola enlazada de Pacientes (O(1) enqueue/dequeue)
- Pila enlazada de Diagnósticos (O(1) push/pop)
- Árbol BST de Médicos (inserción/búsqueda/eliminación recursivas, casos de hoja, un hijo y dos hijos)

Análisis de Complejidad (Big O)

Cola de Pacientes
- enqueue: O(1)
  Justificación: se mantiene referencia al último; insertar ajusta un puntero.
- dequeue: O(1)
  Justificación: se extrae del frente y se ajusta la referencia al siguiente.
- peek: O(1)
  Justificación: acceso directo al primero.
- isEmpty: O(1)
  Justificación: verificación de null en el puntero primero.
- tamanio: O(1)
  Justificación: contador actualizado en cada operación.
- mostrarCola: O(n)
  Justificación: se recorre nodo a nodo para imprimir.

Pila de Diagnósticos
- push: O(1)
- pop: O(1)
- peek: O(1)
- isEmpty: O(1)
- mostrarHistorial: O(n)

BST de Médicos
- insertar: Promedio O(log n), Peor O(n)
  Justificación: altura promedio log n si el árbol no se degenera; peor caso árbol lineal.
- buscar: Promedio O(log n), Peor O(n)
  Justificación: similar a insertar.
- eliminar: Promedio O(log n), Peor O(n)
  Justificación: encontrar nodo y (en caso de dos hijos) hallar sucesor in-order cuesta proporcional a la altura.

Notas de diseño
- Paciente posee su propia PilaHistorial para mantener coherencia del dominio.
- En la eliminación del BST con dos hijos, se usa el sucesor in-order; los datos del sucesor se copian en el nodo a eliminar SIN crear un nuevo objeto, preservando enlaces del árbol.
- Se añadió el método eliminarMedicoMasProductivo para eliminar el médico con mayor productividad (pacientesAtendidos).
