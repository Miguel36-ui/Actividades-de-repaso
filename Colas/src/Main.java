import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cola cola = new Cola();
        Deque deque = new Deque();
        int opcion;

        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Cola FIFO: Enqueue");
            System.out.println("2. Cola FIFO: Dequeue");
            System.out.println("3. Cola FIFO: Mostrar");
            System.out.println("4. Deque: Insertar por izquierda");
            System.out.println("5. Deque: Insertar por derecha");
            System.out.println("6. Deque: Eliminar por izquierda");
            System.out.println("7. Deque: Eliminar por derecha");
            System.out.println("8. Deque: Mostrar");
            System.out.println("9. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el elemento a encolar: ");
                    String e1 = sc.nextLine();
                    cola.enqueue(e1);
                    break;
                case 2:
                    cola.dequeue();
                    break;
                case 3:
                    cola.mostrar();
                    break;
                case 4:
                    System.out.print("Ingresa el elemento a insertar por izquierda: ");
                    String e2 = sc.nextLine();
                    deque.insertarIzquierda(e2);
                    deque.mostrar();
                    break;
                case 5:
                    System.out.print("Ingresa el elemento a insertar por derecha: ");
                    String e3 = sc.nextLine();
                    deque.insertarDerecha(e3);
                    deque.mostrar();
                    break;
                case 6:
                    deque.eliminarIzquierda();
                    deque.mostrar();
                    break;
                case 7:
                    deque.eliminarDerecha();
                    deque.mostrar();
                    break;
                case 8:
                    deque.mostrar();
                    break;
                case 9:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 9);

        sc.close();
    }
}