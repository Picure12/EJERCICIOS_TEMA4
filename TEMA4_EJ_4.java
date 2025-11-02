package TEMA4_EJERCICIOS;

import java.util.Scanner;
import java.util.Random;

public class TEMA4_EJ_4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Introduce la longitud de la cadena:");
        int n = sc.nextInt();

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String cadena = "";

        for (int i = 0; i < n; i++) {
            int indice = random.nextInt(caracteres.length()); // posición aleatoria
            cadena += caracteres.charAt(indice); // añade el carácter a la cadena
        }

        System.out.println("Cadena aleatoria generada: " + cadena);
    }
}
