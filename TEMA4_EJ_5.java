package TEMA4_EJERCICIOS;
import java.util.Scanner;
public class TEMA4_EJ_5 {

    public static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una cadena de texto:");
        String texto = sc.nextLine();


        // LO CONVERTIMOS EN MINUSCULAS Y QUITAMOS LOS ESPACIOS
        texto = texto.toLowerCase().replace(" ", "");

        String invertida = "";

        // INVERTIMOS LA CADENA

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }

        // COMPARAMOS AMBAS CADENAS


        if (texto.equals(invertida)) {

            System.out.println("La cadena es un palíndromo.");
        } else {
            System.out.println("La cadena no es un palíndromo.");
        }
    }
}
