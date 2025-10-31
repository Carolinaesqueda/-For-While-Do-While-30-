package ejercicios;

import java.util.Scanner;

public class MediaNumerosPositivos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double suma = 0;
        int contador = 0;
        double num;

        do {
            System.out.print("Ingresa un número positivo (negativo para salir): ");
            num = input.nextDouble();
            if (num >= 0) {
                suma += num;
                contador++;
            }
        } while (num >= 0);

        if (contador > 0) {
            System.out.println("La media de los números positivos es: " + (suma / contador));
        } else {
            System.out.println("No se ingresaron números positivos.");
        }
    }
}
