package src;

public class MainRehacerDeshacer {
    public static void main(String[] args) {
        PilaRehacerDeshacer<String> deshacer = new PilaRehacerDeshacer<>(10);
        PilaRehacerDeshacer<String> rehacer = new PilaRehacerDeshacer<>(10);

        // Simulamos 5 acciones del usuario
        deshacer.push("Escribir 'Hola'");
        deshacer.push("Agregar espacio");
        deshacer.push("Escribir 'Mundo'");
        deshacer.push("Borrar 'o'");
        deshacer.push("Escribir '!'");
        
        System.out.println("Estado inicial:");
        deshacer.mostrar("Deshacer");
        rehacer.mostrar("Rehacer");

        // Deshacer 2 acciones
        System.out.println("\nDeshaciendo 2 acciones...");
        for (int i = 0; i < 2; i++) {
            String accion = deshacer.pop();
            if (accion != null) {
                rehacer.push(accion);
                System.out.println("Deshecho: " + accion);
            }
        }

        deshacer.mostrar("Deshacer");
        rehacer.mostrar("Rehacer");

        // Rehacer 1 acción
        System.out.println("\nRehaciendo 1 acción...");
        String accionRehacer = rehacer.pop();
        if (accionRehacer != null) {
            deshacer.push(accionRehacer);
            System.out.println("Rehecho: " + accionRehacer);
        }

        deshacer.mostrar("Deshacer");
        rehacer.mostrar("Rehacer");
    }
}

