package src;


public class MainCircular{
    public static void main(String[] args) {
        ColaCircular<String> llamadas = new ColaCircular<>(5);

        // Llegan 8 llamadas
        for (int i = 1; i <= 8; i++) {
            llamadas.enqueue("Llamada" + i);
        }

        System.out.println();
        llamadas.mostrar();
    }
}

