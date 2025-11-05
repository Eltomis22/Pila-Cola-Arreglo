package src;


public class ColaArreglo {
    private int[] cola;
    private int frente;
    private int fin;
    private int cantidad;
    private int capacidad;


    public ColaArreglo(int capacidad){
        this.capacidad = capacidad;
        cola = new int[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }


    public void enqueue(int dato){
        if (isFull()){
            System.out.println("La cola está llena. No se puede agregar el elemento: " + dato);
        }
        else{
            fin = (fin + 1) % capacidad; //avanza de forma circular
            cola[fin] = dato;
            cantidad++;
            System.out.println("Encolado: " + dato);
        }
    }


    public int dequeue(){
        if (isEmpty()){
            System.out.println("La cola está vacía. No se puede desencolar.");
            return -1; // Indicador de cola vacía
        }
        else{
            int valor = cola[frente];
            frente = (frente + 1) % capacidad; //avanza de forma circular
            cantidad--;
            System.out.println("Desencolado: " + valor);
            return valor;
        }
    }


    public int top(){
        if (isEmpty()){
            System.out.println("La cola está vacía. No hay elemento en el frente.");
            return -1; // Indicador de cola vacía
        }
        return cola[frente];
    }


    public boolean isEmpty(){
        return cantidad == 0;
    }


    public boolean isFull(){
        return cantidad == capacidad;
    }


    public void MostrarCola(){
        if (isEmpty()){
            System.out.println("La cola está vacía.");
        }
        else{
            System.out.println("Elementos en la cola:");
            for (int i = 0; i < cantidad; i++){
                int index = (frente + i) % capacidad;
                System.out.println(cola[index] + " ");
            }
            System.out.println();
        }
        
    }
}
