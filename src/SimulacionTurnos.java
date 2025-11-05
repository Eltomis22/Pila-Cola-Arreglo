package src;

public class SimulacionTurnos<T> {
    private T[] cola;
    private int frente;
    private int fin;
    private int cantidad;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public SimulacionTurnos(int capacidad) {
        this.capacidad = capacidad;
        cola = (T[]) new Object[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }


    public void enqueue(T dato){
        if(isFull()){
            System.out.println("La cola está llena. No se puede agregar más elementos.");
        }
        else{
            fin = (fin + 1) % capacidad;
            cola[fin] = dato;
            cantidad++;
        }
    }


    public T dequeue(){
        if(isEmpty()){
            System.out.println("La cola está vacía. No se puede eliminar elementos.");
            return null;
        }
        else{
            T valor = cola[frente];
            frente = (frente + 1) % capacidad;
            cantidad--;
            return valor;
        }
    }


    public T top(){
        if(isEmpty()){
            return null;

        }
        return cola[frente];
    }


    public boolean isEmpty(){
        return cantidad == 0;
    }


    public boolean isFull(){
        return cantidad == capacidad;
    }


    public void mostrarCola(){
        if(isEmpty()){
            System.out.println("La cola está vacía.");
        }
        else{
            System.out.print("Elementos en la cola: ");
            for(int i = 0; i < cantidad; i++){
                int index = (frente + i) % capacidad;
                System.out.println(cola[index] + " ");
            }
            System.out.println();
        }
    }
}