package src;

public class Main2 {
    public static void main(String[] args) {
        ColaArreglo cola = new ColaArreglo(5);

        cola.enqueue(1);
        cola.enqueue(2);
        cola.enqueue(3);
        cola.enqueue(4);

        cola.MostrarCola();

        cola.dequeue();

        cola.MostrarCola();

        System.out.println("Elemento en el frente: " + cola.top());
    }
}
