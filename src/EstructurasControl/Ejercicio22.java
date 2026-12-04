package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Input a number: ");
        double number = sc.nextDouble();
 
        double cube = number * number * number;
 
        System.out.println("The cube of " + number + " is " + cube);
 
        sc.close();
    }
}