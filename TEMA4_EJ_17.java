package TEMA4_EJERCICIOS;
import java.util.Random;
import java.util.Scanner;

public class TEMA4_EJ_17 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(10) + 1; // número entre 1 y 100
        int contador = 0;
        int numero = 0;

        System.out.println("Adivina el número secreto entre 1 y 10");
        do {
            System.out.print("Introduce tu número: ");
            numero = sc.nextInt();
            contador++;
            if (contador == numeroSecreto) {
                System.out.println("Felicidades has acertado el numero ");
            }
        } while (numero != numeroSecreto) ;
        sc.close();
    }
}
