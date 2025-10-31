package ejercicios;

import java.util.Scanner;

public class SecuenciaCuadrados {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingresa un número entero positivo: ");
        int num = input.nextInt();
        int i = 1;

        System.out.println("Cuadrados desde 1 hasta " + num + ":");
        do {
            System.out.println(i + "^2 = " + (i * i));
            i++;
        } while (i <= num);
    }
}
