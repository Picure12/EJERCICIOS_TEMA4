package TEMA4_EJERCICIOS;
import  java.util.Scanner;

public class TEMA4_EJ_12 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            // Menú principal
            System.out.println("---- MENÚ DE OPCIONES ----");
            System.out.println("1. Contar caracteres");
            System.out.println("2. Invertir una cadena");
            System.out.println("3. Contar vocales");
            System.out.println("4. Salir");
            System.out.println("--------------------------");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Introduce una cadena: ");
                    String texto1 = sc.nextLine();
                    System.out.println("La cadena tiene " + texto1.length() + " caracteres.");
                    break;

                case 2:
                    System.out.print("Introduce una cadena: ");
                    String texto2 = sc.nextLine();
                    String invertida = "";
                    for (int i = texto2.length() - 1; i >= 0; i--) {
                        invertida += texto2.charAt(i);
                    }
                    System.out.println("Cadena invertida: " + invertida);
                    break;

                case 3:
                    System.out.print("Introduce una cadena: ");
                    String texto3 = sc.nextLine().toLowerCase();
                    int contadorVocales = 0;
                    for (int i = 0; i < texto3.length(); i++) {
                        char c = texto3.charAt(i);
                        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                            contadorVocales++;
                        }
                    }
                    System.out.println("La cadena tiene " + contadorVocales + " vocales");
                    break;

                case 4:
                    System.out.println(" Saliendo del programa...");
                    break;

                default:
                    System.out.println(" Opción no válida. Intenta de nuevo.");
            }

        } while (opcion != 4);
    }
}
