import java.util.ArrayList;

/**
 * Implementación de MinHeap (montículo mínimo) usando ArrayList.
 * Michael Ramírez Ced 113150466
 */
public class MinHeap {
    private ArrayList<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    /**
     * Inserta un nuevo elemento y mantiene la propiedad de min-heap.
     */
    public void insert(int value) {
        heap.add(value);
        upHeapify(heap.size() - 1);
    }

    /**
     * Up-heapify exhaustivo (burbujea hacia arriba hasta su posición correcta).
     */
    private void upHeapify(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i) < heap.get(parent)) {  // min-heap
                swap(i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    /**
     * Elimina y retorna el elemento mínimo (la raíz).
     */
    public Integer eliminarMin() {
        if (heap.isEmpty()) return null;

        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            downHeapify(0);
        }
        return min;
    }

    /**
     * Down-heapify exhaustivo (burbujea hacia abajo hasta su posición correcta).
     */
    private void downHeapify(int i) {
        int size = heap.size();
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && heap.get(left) < heap.get(smallest)) {
                smallest = left;
            }
            if (right < size && heap.get(right) < heap.get(smallest)) {
                smallest = right;
            }

            if (smallest != i) {
                swap(i, smallest);
                i = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /**
     * Retorna el mínimo sin eliminarlo.
     */
    public Integer peek() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    /**
     * Convierte el arreglo recibido en un min-heap válido (in-place)
     * y actualiza el contenido del arreglo original.
     */
    public void heapify(ArrayList<Integer> arr) {
        if (arr == null || arr.isEmpty()) {
            heap.clear();
            return;
        }

        // Copiamos al heap interno y construimos el montículo en O(n)
        heap = new ArrayList<>(arr);
        int n = heap.size();
        for (int i = n / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }

        // Actualizamos el arreglo original
        arr.clear();
        arr.addAll(heap);
    }

    /**
     * Devuelve una copia del heap actual (útil para mostrar en el menú).
     */
    public ArrayList<Integer> getHeap() {
        return new ArrayList<>(heap);
    }

    @Override
    public String toString() {
        return heap.toString();
    }

    /**
     * Muestra el heap con información de padre para cada nodo.
     * Muy útil para visualizar la estructura interna.
     */
    public void printHeapConPadres() {
        if (heap.isEmpty()) {
            System.out.println("   (Heap vacío)");
            return;
        }

        System.out.println("\nEstructura del Heap actual (con padres):");
        System.out.println("Índice | Valor | Padre (índice) | Valor del padre");
        System.out.println("-------|-------|----------------|-----------------");

        for (int i = 0; i < heap.size(); i++) {
            int parentIdx = (i > 0) ? (i - 1) / 2 : -1;
            String parentValue = (parentIdx >= 0) ? String.valueOf(heap.get(parentIdx)) : "— (raíz)";

            System.out.printf("%-6d | %-5d | %-14d | %s%n",
                    i, heap.get(i), parentIdx, parentValue);
        }
        System.out.println();
    }

}