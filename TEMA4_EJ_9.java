package TEMA4_EJERCICIOS;

import java.util.Scanner;

public class TEMA4_EJ_9 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int numero = sc.nextInt();
        int suma = 0;
        //DESARROLLO

        for (int i = 1; i <= numero; i++) {
            if (i % 2 == 0) {
                suma += i;
                System.out.println(i);
            }
        }
        System.out.println("Suma de los numeros pares:  " + suma);
    }
}
