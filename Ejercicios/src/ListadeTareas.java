package src;

import java.util.Scanner;

public class ListadeTareas {

    static class Nodo {
        String tarea;
        Nodo siguiente;

        Nodo(String tarea) {
            this.tarea = tarea;
        }
    }

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        Nodo cabeza = null; // ta vacia
        boolean terminar = false;

        while (!terminar) {
            System.out.println("\n1) Agregar tarea  2) Eliminar primera  3) Mostrar tareas  4) Salir");
            System.out.print("> ");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Tarea: ");
                    Nodo nuevo = new Nodo(sc.nextLine());
                    if (cabeza == null)
                        cabeza = nuevo;
                    else {
                        Nodo p = cabeza;
                        while (p.siguiente != null)
                            p = p.siguiente;
                        p.siguiente = nuevo;
                    }
                    break;
                case "2":
                    if (cabeza != null) {
                        System.out.println("Eliminada: " + cabeza.tarea);
                        cabeza = cabeza.siguiente;
                    } else {
                        System.out.println("Lista esta vacia");
                    }
                    break;
                case "3":
                    if (cabeza == null) {
                        System.out.println("Lista esta vacia");
                    } else {
                        System.out.println("Tareas:");
                        Nodo p = cabeza;
                        int i = 1;
                        while (p != null) {
                            System.out.println(i++ + ". " + p.tarea);
                            p = p.siguiente;
                        }
                    }
                    break;
                case "4":
                    terminar = true;
                    break;
                default:
                    System.out.println("Opcion no es valida :V");
            }
        }
        sc.close();
    }
}
