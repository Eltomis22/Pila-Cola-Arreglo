package src;

public class PilaRehacerDeshacer<T> {
    private T[] pila;
    private int tope;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public PilaRehacerDeshacer(int capacidad) {
        this.capacidad = capacidad;
        pila = (T[]) new Object[capacidad];
        tope = -1;
    }

    public void push(T dato) {
        if (!isFull()) {
            pila[++tope] = dato;
        }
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

    public void mostrar(String nombre) {
        System.out.print(nombre + ": ");
        if (isEmpty()) {
            System.out.println("(vacía)");
            return;
        }
        for (int i = 0; i <= tope; i++) {
            System.out.print(pila[i] + " | ");
        }
        System.out.println();
    }
}


