package TEMA4_EJERCICIOS;
import java.util.Scanner;

public class TEMA4_EJ_16 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número entero:");
        int numero = sc.nextInt();

        int suma = 0;
        int digito;


        while (numero > 0) {
            digito = numero % 10;
            suma += digito;
            numero /= 10;
        }

        System.out.println("La suma de los dígitos es: " + suma);

        sc.close();
    }
}
