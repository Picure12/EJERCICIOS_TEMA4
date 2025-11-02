package TEMA4_EJERCICIOS;
import  java.util.Scanner;
import  java.util.Random;

public class TEMA4_EJ_19 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int suma = 0;
        int cantidad = 10;


        for (int i = 0; i < cantidad; i++) {
            int num = random.nextInt(100) + 1; // genera número entre 1 y 100
            System.out.println(num);
            suma += num; //
        }

        // Calculamos la media
        double media = (double) suma / cantidad;

        System.out.println("La media de los números es: " + media);
    }
}
