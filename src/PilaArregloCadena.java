package src;

public class PilaArregloCadena <T>{
    private T[] pila;
    private int tope;
    private int capacidad;

    @SuppressWarnings("unchecked")// Para evitar advertencias de conversión de tipos genéricos
    public PilaArregloCadena(int capacidad){
        this.capacidad = capacidad;
        pila = (T[]) new Object[capacidad];// Creación de un arreglo genérico
        tope = -1;
    }


    public void push(T dato){
        if (isFull()){
            System.out.println("La pila está llena.");
        }
        else{
            pila[++tope] = dato;
        }
    }


    public T pop(){
        if (isEmpty()){
            System.out.println("La pila está vacía.");
            return null;// Indicador de pila vacía
        }
        return pila[tope--];
    }


    public T top(){
        if (isEmpty()){
            return null;// Indicador de pila vacía
        }
        return pila[tope];
    }


    public boolean isEmpty(){
        return tope == -1;
    }


    public boolean isFull(){
        return tope == capacidad - 1;
    }
}
