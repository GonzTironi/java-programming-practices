package EstructurasControl;

public class Ejercicio4 {
    public static void main(String[] args) {
        int numero = 1;
        while (numero <= 100) {
            if (numero % 2 == 0 || numero % 3 == 0) {
                System.out.println("The number is: " + numero);
            }
            numero++;
        }
    }
}