package ejercicios;

import java.util.Scanner;

public class VocalesOVocales {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char letra;

        do {
            System.out.print("Ingresa una letra (espacio para salir): ");
            String entrada = input.nextLine();

            // Si el usuario no escribe nada, sigue pidiendo
            if (entrada.isEmpty()) continue;

            letra = entrada.charAt(0);

            // Si la letra es espacio, termina el programa
            if (letra == ' ') break;

            if ("aeiouAEIOU".indexOf(letra) != -1) {
                System.out.println("Es una vocal.");
            } else {
                System.out.println("Es una consonante.");
            }

        } while (true);

        System.out.println("Programa finalizado.");
    }
}
