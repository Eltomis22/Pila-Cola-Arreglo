package src;

public class MainSimulacionTurnos {
    public static void main(String[] args) {
        SimulacionTurnos<String> cola = new SimulacionTurnos<>(5);
        //LLegan los clientes
        cola.enqueue("Ana");
        cola.enqueue("Luis");
        cola.enqueue("Marta");
        cola.enqueue("Pedro");

        System.out.println("Cola inicial:");
        cola.mostrarCola();
        //Atendiendo a los clientes

        System.out.println("\nAtendiendo a los clientes:");
        System.out.println("Atendiendo a: " + cola.dequeue());
        System.out.println("Atendiendo a: " + cola.dequeue());

        System.out.println("\nCola después de atender a dos clientes:");
        cola.mostrarCola();

    }
}
