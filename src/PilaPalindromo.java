package src;

public class PilaPalindromo<T> {
    private T[] pila;
    private int tope;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public PilaPalindromo(int capacidad) {
        this.capacidad = capacidad;
        pila = (T[]) new Object[capacidad];
        tope = -1;
    }

    public void push(T dato) {
        if (isFull()) return;
        pila[++tope] = dato;
    }

    public T pop() {
        if (isEmpty()) return null;
        return pila[tope--];
    }

    public T top() {
        if (isEmpty()) return null;
        return pila[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == capacidad - 1;
    }
}

