package src;
import java.util.Scanner;
import java.util.Stack;

public class Pila {
        public void ejecutar() {


        Stack<Integer> pila = new Stack<>();
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n===== MENÚ PILA ISRA Y ARMANDO =====");
            System.out.println("1. Agregar elemento");
            System.out.println("2. Ver elemento superior");
            System.out.println("3. Quitar ultimo agregado");
            System.out.println("4. Mostrar pila");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            
            opcion = sc.nextInt();
            
            switch(opcion) {
                case 1:
                    System.out.print("Ingresa un numero para apilar: ");
                    int num = sc.nextInt();
                    pila.push(num);
                    System.out.println("Elemento " + num + " agregado a la pila.");
                    break;
                    
                case 2:
                    if (!pila.isEmpty()) {
                        System.out.println("Elemento superior: " + pila.peek());
                    } else {
                        System.out.println("La pila está vacia.");
                    }
                    break;
                    
                case 3:
                    if (!pila.isEmpty()) {
                        int quitado = pila.pop();
                        System.out.println("Elemento quitado: " + quitado);
                    } else {
                        System.out.println("La pila está vacia.");
                    }
                    break;
                    
                case 4:
                    System.out.println("Estado actual de la pila: " + pila);
                    break;
                    
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                    
                default:
                    System.out.println("Opcion no valida, intenta de nuevo.");
            }
        } while(opcion != 5);
        
        sc.close();
    }
}
