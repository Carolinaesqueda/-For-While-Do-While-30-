package ejercicios;

import java.util.Scanner;

public class SecuenciaAritmetica {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingresa el primer número de la secuencia: ");
        int inicio = input.nextInt();

        System.out.print("Ingresa la diferencia entre los números: ");
        int diferencia = input.nextInt();

        System.out.print("Ingresa el número máximo hasta el cual generar la secuencia: ");
        int maximo = input.nextInt();

        int actual = inicio;

        System.out.println("Secuencia aritmética:");
        do {
            System.out.print(actual + " ");
            actual += diferencia;
        } while (actual <= maximo);
    }
}
