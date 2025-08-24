package src;
import java.util.HashMap;

public class Hash{
            public void ejecutar() {


    // Tabla de calificaciones: estudiante -> calificación
        HashMap<String, Double> calificaciones = new HashMap<>();

        // Agregar estudiantes y sus calificaciones rama main ctrcgcgy
        calificaciones.put("Miguel", 9.5);
        calificaciones.put("Armando", 8.7);
        calificaciones.put("Israel", 7.8);
        calificaciones.put("Eduardo", 6.9);
        calificaciones.put("Kevin", 9.0);
        calificaciones.put("Arturo", 8.5);
        calificaciones.put("Christian", 7.5);
        calificaciones.put("Maria Jose", 6.5);
        calificaciones.put("Miguel Tress", 10.);

        // Buscar calificación de un estudiante
        String estudiante = "Miguel";
        Double nota = calificaciones.get(estudiante);
        System.out.println("Calificación de " + estudiante + ": " + nota);

        // Verificar si un estudiante está en la tabla
        String buscar = "Kevin";
        if (calificaciones.containsKey(buscar)) {
            System.out.println(buscar + " está en la tabla de calificaciones.");
        } else {
            System.out.println(buscar + " no está en la tabla de calificaciones.");
        }
    }
}