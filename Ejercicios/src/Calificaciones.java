package src;
import java.util.Scanner;

public class Calificaciones {
    public static void ejecutar() {
        double[] calificaciones = new double[5];
        Scanner scanner = new Scanner(System.in);
        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            double nota;
            do {
                System.out.print("Ingrese la calificación " + (i + 1) + " (5 - 10): ");
                nota = scanner.nextDouble();

                if (nota < 5 || nota > 10) {
                    System.out.println("Error: la calificación debe estar entre 5 y 10.");
                }
            } while (nota < 5 || nota > 10);

            calificaciones[i] = nota;
            suma += calificaciones[i];
        }

        double promedio = suma / calificaciones.length;
        System.out.println("El promedio de las calificaciones es: " + promedio);
    }
}