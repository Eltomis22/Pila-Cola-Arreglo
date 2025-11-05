package src;


public class ColaImpresora<T> {
    private T[] cola;
    private int frente;
    private int fin;
    private int cantidad;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public ColaImpresora(int capacidad) {
        this.capacidad = capacidad;
        cola = (T[]) new Object[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }

    public void enqueue(T dato) {
        if (isFull()) {
            System.out.println("⚠️ La cola está llena.");
            return;
        }
        fin = (fin + 1) % capacidad;
        cola[fin] = dato;
        cantidad++;
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.println("⚠️ La cola está vacía.");
            return null;
        }
        T valor = cola[frente];
        frente = (frente + 1) % capacidad;
        cantidad--;
        return valor;
    }

    public boolean isEmpty() {
        return cantidad == 0;
    }

    public boolean isFull() {
        return cantidad == capacidad;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("La cola está vacía.");
            return;
        }
        System.out.print("Cola: ");
        for (int i = 0; i < cantidad; i++) {
            int index = (frente + i) % capacidad;
            System.out.print(cola[index] + " ");
        }
        System.out.println();
    }
}