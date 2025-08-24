package src;
import java.util.LinkedList;   
import java.util.Scanner; 

public class ColaYDeque {
    private LinkedList<Integer> colaFIFO; // Cola básica FIFO
    private LinkedList<Integer> deque;    // Doble cola (Deque)

    public ColaYDeque() {
        colaFIFO = new LinkedList<>();
        deque = new LinkedList<>();
    }

    // ------------------ MÉTODOS COLA BÁSICA ------------------
    public void enqueue(int elemento) {
        colaFIFO.addLast(elemento);
        System.out.println("Elemento " + elemento + " agregado a la cola.");
    }

    public void dequeue() {
        if (colaFIFO.isEmpty()) {
            System.out.println("La cola está vacía.");
        } else {
            int eliminado = colaFIFO.removeFirst();
            System.out.println("Elemento eliminado: " + eliminado);
        }
    }

    public void mostrarCola() {
        System.out.println("Estado de la cola FIFO: " + colaFIFO);
    }

    // ------------------ MÉTODOS DEQUE ------------------
    public void insertarIzquierda(int elemento) {
        deque.addFirst(elemento);
        System.out.println("Insertado por izquierda: " + elemento);
    }

    public void insertarDerecha(int elemento) {
        deque.addLast(elemento);
        System.out.println("Insertado por derecha: " + elemento);
    }

    public void eliminarIzquierda() {
        if (deque.isEmpty()) {
            System.out.println("La deque está vacía.");
        } else {
            int eliminado = deque.removeFirst();
            System.out.println("Eliminado por izquierda: " + eliminado);
        }
    }

    public void eliminarDerecha() {
        if (deque.isEmpty()) {
            System.out.println("La deque está vacía.");
        } else {
            int eliminado = deque.removeLast();
            System.out.println("Eliminado por derecha: " + eliminado);
        }
    }

    public void mostrarDeque() {
        System.out.println("Estado de la deque: " + deque);
    }

    // ------------------ MENÚ PRINCIPAL ------------------
    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        int opcion, subopcion, valor;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Cola básica FIFO");
            System.out.println("2. Deque (doble cola)");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: // Cola básica FIFO
                    do {
                        System.out.println("\n--- Cola básica FIFO ---");
                        System.out.println("1. Enqueue (agregar)");
                        System.out.println("2. Dequeue (eliminar primero)");
                        System.out.println("3. Mostrar cola");
                        System.out.println("4. Regresar al menú principal");
                        System.out.print("Elige una opción: ");
                        subopcion = sc.nextInt();

                        switch (subopcion) {
                            case 1:
                                System.out.print("Ingresa el elemento: ");
                                valor = sc.nextInt();
                                enqueue(valor);
                                break;
                            case 2:
                                dequeue();
                                break;
                            case 3:
                                mostrarCola();
                                break;
                            case 4:
                                System.out.println("Regresando...");
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }
                    } while (subopcion != 4);
                    break;

                case 2: // Deque
                    do {
                        System.out.println("\n--- Deque (doble cola) ---");
                        System.out.println("1. Insertar izquierda");
                        System.out.println("2. Insertar derecha");
                        System.out.println("3. Eliminar izquierda");
                        System.out.println("4. Eliminar derecha");
                        System.out.println("5. Mostrar deque");
                        System.out.println("6. Regresar al menú principal");
                        System.out.print("Elige una opción: ");
                        subopcion = sc.nextInt();

                        switch (subopcion) {
                            case 1:
                                System.out.print("Ingresa el elemento: ");
                                valor = sc.nextInt();
                                insertarIzquierda(valor);
                                break;
                            case 2:
                                System.out.print("Ingresa el elemento: ");
                                valor = sc.nextInt();
                                insertarDerecha(valor);
                                break;
                            case 3:
                                eliminarIzquierda();
                                break;
                            case 4:
                                eliminarDerecha();
                                break;
                            case 5:
                                mostrarDeque();
                                break;
                            case 6:
                                System.out.println("Regresando...");
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }
                    } while (subopcion != 6);
                    break;

                case 3:
                    System.out.println("Saliendo del menú de Cola y Deque...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);
    }
}
