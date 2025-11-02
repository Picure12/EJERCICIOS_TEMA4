package TEMA4_EJERCICIOS;
import java.util.Random;

public class TEMA4_EJ_13 {
    static void main() {
        //RANDOM Y STRING

        Random random = new Random();

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String contrasena = "";

        //DESARROLLO

        for (int i = 0; i < 8; i++) {
            int indice = random.nextInt(caracteres.length());
            contrasena += caracteres.charAt(indice);
        }

        System.out.println(" Contraseña aleatoria: " + contrasena);
    }

}
