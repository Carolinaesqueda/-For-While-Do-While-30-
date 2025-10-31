package ejercicios;

import java.util.Scanner;
import java.util.Random;

public class AdivinarNumero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        int intento;

        System.out.println("Adivina el número entre 1 y 100");

        do {
            System.out.print("Tu intento: ");
            intento = input.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo.");
            } else if (intento > numeroSecreto) {
                System.out.println("Demasiado alto.");
            } else {
                System.out.println("¡Correcto! El número era " + numeroSecreto);
            }
        } while (intento != numeroSecreto);
    }
}
