import java.util.LinkedList;

class Deque {
    private LinkedList<String> elementos;

    public Deque() {
        elementos = new LinkedList<>();
    }

    // Insertar por izquierda
    public void insertarIzquierda(String dato) {
        elementos.addFirst(dato);
        System.out.println("Se insertó por la izquierda: " + dato);
    }

    // Insertar por derecha
    public void insertarDerecha(String dato) {
        elementos.addLast(dato);
        System.out.println("Se insertó por la derecha: " + dato);
    }

    // Eliminar por izquierda
    public void eliminarIzquierda() {
        if (estaVacia()) {
            System.out.println("La deque está vacía.");
        } else {
            String eliminado = elementos.removeFirst();
            System.out.println("Se eliminó por la izquierda: " + eliminado);
        }
    }

    // Eliminar por derecha
    public void eliminarDerecha() {
        if (estaVacia()) {
            System.out.println("La deque está vacía.");
        } else {
            String eliminado = elementos.removeLast();
            System.out.println("Se eliminó por la derecha: " + eliminado);
        }
    }

    // Mostrar contenido
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La deque está vacía.");
        } else {
            System.out.println("Estado de la deque: " + elementos);
        }
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }
}
