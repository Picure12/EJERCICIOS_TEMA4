package TEMA4_EJERCICIOS;
import java.util.Scanner;

public class TEMA4_EJ_15 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número:");
        int numero = sc.nextInt();

        int contador = 0;


        if (numero == 0) {
            contador = 1;
        } else {

            while (numero > 0) {
                numero /= 10;
                contador++;
            }
        }

        System.out.println("El número tiene " + contador + " dígitos.");
        sc.close();
    }
}
