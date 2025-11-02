package TEMA4_EJERCICIOS;
import java.util.Scanner;

public class TEMA4_EJ_14 {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una cadena de texto:");
        String texto = sc.nextLine();

        String resultado = "";


        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (Character.isLowerCase(c)) {
                resultado += Character.toUpperCase(c);
            }

            else if (Character.isUpperCase(c)) {
                resultado += Character.toLowerCase(c);
            }

            else {
                resultado += c;
            }
        }

        System.out.println("Cadena cambiada:");
        System.out.println(resultado);

        sc.close();

    }
}
