package TEMA4_EJERCICIOS;

import java.util.Scanner;

public class TEMA4_EJ_11 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una frase:");
        String texto = sc.nextLine().trim();

        int contador = 0;
        boolean dentroDePalabra = false;


        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);


            if (c != ' ' && !dentroDePalabra) {
                dentroDePalabra = true;
                contador++;
            }

            else if (c == ' ') {
                dentroDePalabra = false;
            }
        }

        System.out.println("La frase contiene " + contador + " palabras.");
    }
}
