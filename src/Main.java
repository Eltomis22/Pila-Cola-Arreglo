package src;


public class Main {
    public static void main(String[] args) {
        PilaArreglo pila = new PilaArreglo(5);

        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);

        pila.mostrar();

        pila.pop();
        pila.pop();

        pila.mostrar();

        System.out.println("Elemento en el tope: " + pila.top());
    }
}
