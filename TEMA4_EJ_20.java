package TEMA4_EJERCICIOS;

public class TEMA4_EJ_20 {
    static void main() {
        System.out.println("Multiplos de 5 entre 1 y 100");
        for (int i = 1; i <= 100; i++) {
            if(i % 5 == 0){
                System.out.println(i);
            }
        }
    }
}
