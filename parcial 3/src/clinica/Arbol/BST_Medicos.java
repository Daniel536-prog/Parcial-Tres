package clinica.Arbol;

/**
 * Árbol Binario de Búsqueda (BST) de Médicos. Implementado de manera recursiva y
 * sin colecciones de java.util.
 */
public class BST_Medicos {
    private Medico raiz;

    /**
     * Crea un BST vacío.
     */
    public BST_Medicos() {
        this.raiz = null;
    }

    /**
     * Inserta un nuevo médico en el árbol.
     * @param m Médico a insertar (clave: código)
     */
    public void insertar(Medico m) {
        raiz = insertarRec(raiz, m);
    }

    /**
     * Inserción recursiva en BST.
     * @param nodo Nodo actual
     * @param m Médico a insertar
     * @return Nuevo nodo raíz del subárbol
     */
    private Medico insertarRec(Medico nodo, Medico m) {
        if (nodo == null) return m;
        if (m.getCodigo() < nodo.getCodigo()) {
            nodo.izquierda = insertarRec(nodo.izquierda, m);
        } else if (m.getCodigo() > nodo.getCodigo()) {
            nodo.derecha = insertarRec(nodo.derecha, m);
        } else {
            // Si el código ya existe, se puede decidir actualizar o ignorar. Ignoramos.
        }
        return nodo;
    }

    /**
     * Busca un médico por código.
     * @param codigo Código del médico
     * @return Instancia del médico o null si no se encuentra
     */
    public Medico buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    /**
     * Búsqueda recursiva en BST.
     * @param nodo Nodo actual
     * @param codigo Código a buscar
     * @return Médico o null
     */
    private Medico buscarRec(Medico nodo, int codigo) {
        if (nodo == null) return null;
        if (codigo == nodo.getCodigo()) return nodo;
        if (codigo < nodo.getCodigo()) return buscarRec(nodo.izquierda, codigo);
        return buscarRec(nodo.derecha, codigo);
    }

    /**
     * Elimina un médico por código manejando los tres casos: hoja, un hijo, dos hijos.
     * @param codigo Código a eliminar
     */
    public void eliminar(int codigo) {
        raiz = eliminarRec(raiz, codigo);
    }

    /**
     * Eliminación recursiva en BST.
     * @param nodo Nodo actual
     * @param codigo Código a eliminar
     * @return Nueva raíz del subárbol
     */
    private Medico eliminarRec(Medico nodo, int codigo) {
        if (nodo == null) return null;
        if (codigo < nodo.getCodigo()) {
            nodo.izquierda = eliminarRec(nodo.izquierda, codigo);
        } else if (codigo > nodo.getCodigo()) {
            nodo.derecha = eliminarRec(nodo.derecha, codigo);
        } else {
            // Caso 1: nodo hoja o un hijo
            if (nodo.izquierda == null) return nodo.derecha;
            if (nodo.derecha == null) return nodo.izquierda;
            // Caso 2: dos hijos -> reemplazar por sucesor in-order (mínimo del subárbol derecho)
            Medico sucesor = minimo(nodo.derecha);
            // Copiar datos del sucesor preservando los hijos del nodo actual
            nodo = copiarDatos(nodo, sucesor);
            // Eliminar el sucesor del subárbol derecho
            nodo.derecha = eliminarRec(nodo.derecha, sucesor.getCodigo());
        }
        return nodo;
    }

    /**
     * Copia los datos de src en dst manteniendo las referencias de hijos de dst.
     * @param dst Nodo destino (se sobreescriben sus campos de datos)
     * @param src Nodo origen cuyos datos se copian
     * @return Nodo destino con datos copiados
     */
    private Medico copiarDatos(Medico dst, Medico src) {
        // Sobrescribir campos sin crear un nuevo objeto para preservar enlaces del árbol
        dst.setCodigo(src.getCodigo());
        dst.setNombre(src.getNombre());
        dst.setEspecialidad(src.getEspecialidad());
        dst.setTurno(src.getTurno());
        dst.setPacientesAtendidos(src.getPacientesAtendidos());
        return dst;
    }

    /**
     * Obtiene el nodo con el valor mínimo (más a la izquierda) de un subárbol.
     * @param nodo Raíz del subárbol
     * @return Nodo con el mínimo código
     */
    private Medico minimo(Medico nodo) {
        Medico actual = nodo;
        while (actual != null && actual.izquierda != null) {
            actual = actual.izquierda;
        }
        return actual;
    }

    /**
     * Recorre el árbol en in-orden e imprime los códigos.
     */
    public void inOrden() {
        inOrdenRec(raiz);
    }

    /**
     * Recorrido recursivo in-orden.
     * @param nodo Nodo actual
     */
    private void inOrdenRec(Medico nodo) {
        if (nodo == null) return;
        inOrdenRec(nodo.izquierda);
        System.out.print(nodo.getCodigo() + " ");
        inOrdenRec(nodo.derecha);
    }

    /**
     * Recorre el árbol en pre-orden e imprime los códigos.
     */
    public void preOrden() {
        preOrdenRec(raiz);
    }

    /**
     * Recorrido recursivo pre-orden.
     * @param nodo Nodo actual
     */
    private void preOrdenRec(Medico nodo) {
        if (nodo == null) return;
        System.out.print(nodo.getCodigo() + " ");
        preOrdenRec(nodo.izquierda);
        preOrdenRec(nodo.derecha);
    }

    /**
     * Recorre el árbol en post-orden e imprime los códigos.
     */
    public void postOrden() {
        postOrdenRec(raiz);
    }

    /**
     * Recorrido recursivo post-orden.
     * @param nodo Nodo actual
     */
    private void postOrdenRec(Medico nodo) {
        if (nodo == null) return;
        postOrdenRec(nodo.izquierda);
        postOrdenRec(nodo.derecha);
        System.out.print(nodo.getCodigo() + " ");
    }

    /**
     * Calcula la altura del árbol. Árbol vacío = 0. Un solo nodo = 1.
     * @return Altura del árbol
     */
    public int altura() {
        return alturaRec(raiz);
    }

    /**
     * Cálculo recursivo de altura.
     * @param nodo Nodo actual
     * @return Altura del subárbol
     */
    private int alturaRec(Medico nodo) {
        if (nodo == null) return 0;
        int hi = alturaRec(nodo.izquierda);
        int hd = alturaRec(nodo.derecha);
        return Math.max(hi, hd) + 1;
    }

    /**
     * Elimina el médico con mayor número de pacientes atendidos.
     * Si hay empate, elimina el primero encontrado en recorrido in-order.
     */
    public void eliminarMedicoMasProductivo() {
        if (raiz == null) return;
        MaxInfo info = new MaxInfo();
        encontrarMax(raiz, info);
        if (info.codigoMax != null) eliminar(info.codigoMax);
    }

    /** Estructura auxiliar para rastrear el máximo. */
    private static class MaxInfo {
        Integer codigoMax = null;
        int max = Integer.MIN_VALUE;
    }

    /**
     * Recorre el árbol y actualiza el máximo de pacientesAtendidos.
     * @param nodo Nodo actual
     * @param info Acumulador del máximo
     */
    private void encontrarMax(Medico nodo, MaxInfo info) {
        if (nodo == null) return;
        encontrarMax(nodo.izquierda, info);
        if (nodo.getPacientesAtendidos() > info.max) {
            info.max = nodo.getPacientesAtendidos();
            info.codigoMax = nodo.getCodigo();
        }
        encontrarMax(nodo.derecha, info);
    }
}
