package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
 
        do {
            System.out.print("Ingresá un número del 1 al 30: ");
            number = sc.nextInt();
        } while (number < 1 || number > 30);
 
        boolean isPrime = number > 1; 
 
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break; 
            }
        }
 
        if (isPrime) {
            System.out.println(number + " is prime.");
        } else {
            System.out.println(number + "  is not prime.");
        }
 
        sc.close();
    }
}