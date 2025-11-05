package src;

public class ColaCircular<T> {
    private T[] cola;
    private int frente;
    private int fin;
    private int cantidad;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public ColaCircular(int capacidad) {
        this.capacidad = capacidad;
        cola = (T[]) new Object[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }

    public void enqueue(T dato) {
        // Si está llena, sobrescribimos el más antiguo
        if (isFull()) {
            frente = (frente + 1) % capacidad; // descartamos el más viejo
            cantidad--;
            System.out.println("⚠️ Cola llena, sobrescribiendo llamada más antigua...");
        }

        fin = (fin + 1) % capacidad;
        cola[fin] = dato;
        cantidad++;
        System.out.println(" Llega llamada: " + dato);
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.println("No hay llamadas en espera.");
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
            System.out.println("No hay llamadas en cola.");
            return;
        }

        System.out.print("Estado actual de la cola: ");
        for (int i = 0; i < cantidad; i++) {
            int index = (frente + i) % capacidad;
            System.out.print(cola[index] + " ");
        }
        System.out.println();
    }
}

