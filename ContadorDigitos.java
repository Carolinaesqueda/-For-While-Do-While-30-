package ejercicios;

import java.util.Scanner;

public class ContadorDigitos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingresa un número entero: ");
        int num = input.nextInt();

        int contador = 0;
        int temp = Math.abs(num);
        do {
            temp /= 10;
            contador++;
        } while (temp != 0);

        System.out.println("El número tiene " + contador + " dígitos.");
    }
}
