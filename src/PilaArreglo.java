package src;

public class PilaArreglo {
    private int[] pila;
    private int tope;
    private int capacidad;

    public PilaArreglo(int capacidad) {
        this.capacidad = capacidad;
        pila = new int[capacidad];
        tope = -1;
    }

    public void push(int dato) {
        if (isFull()) {
            System.out.println("La pila está llena.");
        } else {
            pila[++tope] = dato;
            System.out.println("Apilado: " + dato);
        }
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("La pila está vacía.");
            return -1;
        } else {
            int valor = pila[tope--];
            System.out.println("Desapilado: " + valor);
            return valor;
        }
    }

    public int top() {
        if (isEmpty()) {
            System.out.println("La pila está vacía.");
            return -1;
        }
        return pila[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == capacidad - 1;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("La pila está vacía.");
        } else {
            System.out.print("Contenido de la pila: ");
            for (int i = 0; i <= tope; i++) {
                System.out.print(pila[i] + " ");
            }
            System.out.println();
        }
    }
}
