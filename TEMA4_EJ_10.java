package TEMA4_EJERCICIOS;

import java.util.Scanner;

public class TEMA4_EJ_10 {
    static void main() {
        String texto;
        String masLarga = "";
        int contador = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe varias cadenas (escribe 'salir' para terminar):");


        while (true) {
            System.out.print("Cadena: ");
            texto = sc.nextLine();

            if (texto.equalsIgnoreCase("salir")) {
                break; //
            }
            contador++;

            if (texto.length() > masLarga.length()) {
                masLarga = texto;
            }
        }

        if (contador > 0) {
            System.out.println("La cadena más larga fue: " + masLarga);
        } else {
            System.out.println("No se introdujo ninguna cadena.");
        }

    }
}
