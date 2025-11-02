package TEMA4_EJERCICIOS;
import java.util.Scanner;
public class TEMA4_EJ_3 {
    static void main() {


        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una cadena de texto:");
        String texto = sc.nextLine();

        String invertida = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }

        System.out.println("La cadena invertida es: " + invertida);
    }
}
