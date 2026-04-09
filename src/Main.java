import java.util.ArrayList;
import java.util.Scanner;

/*
 * Menú de consola para operaciones del MinHeap.
 */
public class Main {
    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n");
            System.out.println("MIN-HEAP");
            System.out.println("1. Insertar elemento nuevo");
            System.out.println("2. Eliminar elemento mínimo");
            System.out.println("3. Ver mínimo sin eliminar");
            System.out.println("4. Heapify (convertir arreglo en min-heap)");
            System.out.println("5. Mostrar heap actual");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción → ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Valor a insertar: ");
                    int valor = sc.nextInt();
                    minHeap.insert(valor);
                    System.out.println("Insertado correctamente");
                    break;

                case 2:
                    Integer eliminado = minHeap.eliminarMin();
                    if (eliminado != null) {
                        System.out.println("Mínimo eliminado: " + eliminado);
                    } else {
                        System.out.println("Heap vacío");
                    }
                    break;

                case 3:
                    Integer minimo = minHeap.peek();
                    if (minimo != null) {
                        System.out.println("Mínimo actual: " + minimo);
                    } else {
                        System.out.println("Heap vacío");
                    }
                    break;

                case 4:
                    System.out.println("Ingresa los números separados por espacio:");
                    System.out.print("Ejemplo: 5 3 8 1 9 4 7 \n");
                    String[] numeros = sc.nextLine().trim().split("\\s+");
                    ArrayList<Integer> arr = new ArrayList<>();
                    for (String num : numeros) {
                        if (!num.isEmpty()) arr.add(Integer.parseInt(num));
                    }
                    minHeap.heapify(arr);
                    System.out.println("Arreglo convertido en min-heap: " + arr);
                    break;

                case 5:
                    System.out.println("Heap actual: " + minHeap);
                    minHeap.printHeapConPadres();
                    break;

                case 6:
                    System.out.println("Gracias por utilizar el MinHeap!");
                    break;

                default:
                    System.out.println("Opción incorrecta. Intente de nuevo.");
            }
        } while (opcion != 6);

        sc.close();
    }
}