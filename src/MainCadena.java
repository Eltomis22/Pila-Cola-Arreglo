package src;

import java.util.Scanner;

public class MainCadena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese una cadena de texto: ");
        String texto = scanner.nextLine();

        PilaArregloCadena<Character> pila = new PilaArregloCadena<>(texto.length());

        // Apilar cada carácter de la cadena
        for(char c : texto.toCharArray()){
            pila.push(c);
        }

        StringBuilder textoInvertido = new StringBuilder();
        
        // Desapilar cada carácter para invertir la cadena
        while(!pila.isEmpty()){
            textoInvertido.append(pila.pop());
        }
        System.out.println("Cadena invertida: " + textoInvertido.toString());
        scanner.close();
    }
}
