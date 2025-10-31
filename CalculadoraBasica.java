package ejercicios;

import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- Calculadora Básica ---");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            int opcion = input.nextInt();

            if (opcion == 5) break;

            System.out.print("Ingresa el primer número: ");
            double a = input.nextDouble();
            System.out.print("Ingresa el segundo número: ");
            double b = input.nextDouble();

            switch (opcion) {
                case 1 -> System.out.println("Resultado: " + (a + b));
                case 2 -> System.out.println("Resultado: " + (a - b));
                case 3 -> System.out.println("Resultado: " + (a * b));
                case 4 -> {
                    if (b != 0) System.out.println("Resultado: " + (a / b));
                    else System.out.println("Error: división entre cero.");
                }
                default -> System.out.println("Opción no válida.");
            }
        }

        System.out.println("Programa terminado.");
    }
}
