package TEMA4_EJERCICIOS;
import java.util.Scanner;

public class TEMA4_EJ_18 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una cadena de texto:");
        String texto = sc.nextLine().toLowerCase();

        int contador = 0;

        // BUSCAMOS CARACTER POR CARACTER

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

        if (Character.isLetter(c)) {
            if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')) {
                contador++;
            }
        }
    }
        System.out.println("La cadena contiene " + contador + " consonantes.");
    }
}
