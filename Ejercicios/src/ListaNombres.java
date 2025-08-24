package src;
import java.util.ArrayList;
import java.util.Scanner;

public class ListaNombres {
        public void ejecutar() {


    // Crear lista vacía
        ArrayList<String> listaTareas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        String entrada;

        System.out.println("=== Lista de Nombres ===");
        System.out.println("Escribe 'salir' para terminar.\n");

        // Leer mientras no sea "salir"
        do {
            System.out.print("Ingrese un nombre: ");
            entrada = scanner.nextLine();

            if (!entrada.equalsIgnoreCase("salir")) {
                listaTareas.add(entrada);
            }

        } while (!entrada.equalsIgnoreCase("salir"));

        // Mostrar todas las tareas
        System.out.println("\n--- Nombres ingresados ---");
        for (String tarea : listaTareas) {
            System.out.println("- " + tarea);
        }

        scanner.close();
    }
}
