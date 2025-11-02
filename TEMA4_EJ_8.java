package TEMA4_EJERCICIOS;
import java.util.Scanner;
import java.util.Random;

public class TEMA4_EJ_8 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; // número entre 1 y 100
        int contador = 0;
        int intento = 0;

        System.out.println("Adivina el número secreto entre 1 y 100");
        do {
            System.out.print("Introduce tu número: ");
            intento = sc.nextInt();
            contador++;
            if (contador == numeroSecreto) {
                System.out.println("Felicidades el has acertado el numero ");
            }
            } while (intento != numeroSecreto) ;
            sc.close();
        }
    }