package src;

public class ColaPalindromo<T> {
    private T[] cola;
    private int frente;
    private int fin;
    private int cantidad;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public ColaPalindromo(int capacidad) {
        this.capacidad = capacidad;
        cola = (T[]) new Object[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }

    public void enqueue(T dato) {
        if (isFull()) return;
        fin = (fin + 1) % capacidad;
        cola[fin] = dato;
        cantidad++;
    }

    public T dequeue() {
        if (isEmpty()) return null;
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
}