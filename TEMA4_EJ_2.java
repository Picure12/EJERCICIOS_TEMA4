package TEMA4_EJERCICIOS;

import java.util.Scanner;

public class TEMA4_EJ_2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una cadena de texto: ");
        String texto = sc.nextLine();
        System.out.println("Introduce una letra para buscar: ");
        char letra = sc.next().charAt(0);
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == letra) {
                contador++;
            }
        }
        System.out.println(" La letra" +letra +" aparece " +contador + " veces en la cadena de texto");
    }
}
