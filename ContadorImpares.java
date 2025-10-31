package ejercicios;

import java.util.Scanner;

public class ContadorImpares {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingresa un número entero positivo: ");
        int num = input.nextInt();
        int i = 1;

        System.out.println("Números impares hasta " + num + ":");
        do {
            if (i % 2 != 0) System.out.println(i);
            i++;
        } while (i <= num);
    }
}
