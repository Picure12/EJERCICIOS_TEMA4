package TEMA4_EJERCICIOS;

import java.util.Scanner;

public class TEMA4_EJ_1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        System.out.println("Introduce una cadena de texto:");
        String cadena = sc.nextLine();

        for (int i = 0; i < cadena.length(); i++) {
            contador++;
        }
        System.out.println("La cadena tiene " + contador + " caracteres:");
    }
}
