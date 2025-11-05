package src;


public class MainImpresora {
    public static void main(String[] args) {
        ColaImpresora<String> colaImpresion = new ColaImpresora<>(10);

        // Llegan 5 documentos
        for (int i = 1; i <= 5; i++) {
            String doc = "Doc" + i;
            colaImpresion.enqueue(doc);
            System.out.println("Llega a la cola: " + doc);
        }

        System.out.println("\nEstado inicial de la cola:");
        colaImpresion.mostrar();

        // Se imprimen 3 documentos
        System.out.println("\n Imprimiendo 3 documentos...");
        for (int i = 0; i < 3; i++) {
            String doc = colaImpresion.dequeue();
            if (doc != null)
                System.out.println("Imprimiendo: " + doc);
        }

        System.out.println("\nCola después de imprimir:");
        colaImpresion.mostrar();
    }
}



