package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Calificaciones");
            System.out.println("2. Lista de Nombres");
            System.out.println("3. Lista de Tareas");
            System.out.println("4. Pila (operaciones basicas)");
            System.out.println("5. Colas");
            System.out.println("6. HashMap");
            System.out.println("7. Salir");

            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                new Calificaciones().ejecutar();
                    break;
                case 2:
                    ListaNombres listaNombres = new ListaNombres();
                    listaNombres.ejecutar();

                    new ListaNombres();
                    break; 
                case 3:
                    new ListadeTareas().ejecutar();
                    break;
                case 4:
                    new Pila().ejecutar();
                    break;
                case 5:
                    new ColaYDeque().ejecutar();
                    break;
                case 6:
                    new Hash().ejecutar();
                    break;

                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }
        } while (opcion != 7);

    }

}
