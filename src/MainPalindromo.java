package src;

import java.util.Scanner;

public class MainPalindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una palabra o frase: ");
        String texto = sc.nextLine();

        // Normalizar: eliminar espacios y pasar a minúsculas
        texto = texto.replaceAll("\\s+", "").toLowerCase();

        PilaPalindromo<Character> pila = new PilaPalindromo<>(texto.length());
        ColaPalindromo<Character> cola = new ColaPalindromo<>(texto.length());

        // Llenamos la pila y la cola
        for (char c : texto.toCharArray()) {
            pila.push(c);
            cola.enqueue(c);
        }

        boolean esPalindromo = true;
        while (!pila.isEmpty() && !cola.isEmpty()) {
            if (!pila.pop().equals(cola.dequeue())) {
                esPalindromo = false;
                break;
            }
        }
        if (esPalindromo) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es un palíndromo");
        }

        sc.close();
    }
}

