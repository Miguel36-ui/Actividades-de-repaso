import java.util.LinkedList;

class Cola {
    private LinkedList<String> elementos;

    public Cola() {
        elementos = new LinkedList<>();
    }

    // Agregar elemento (enqueue)
    public void enqueue(String dato) {
        elementos.addLast(dato);
        System.out.println("Se agregó: " + dato);
    }

    // Quitar y mostrar el primero (dequeue)
    public void dequeue() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
        } else {
            String eliminado = elementos.removeFirst();
            System.out.println("Se eliminó: " + eliminado);
        }
    }

    // Mostrar estado de la cola
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
        } else {
            System.out.println("Estado de la cola: " + elementos);
        }
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }
}