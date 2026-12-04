package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("First number: ");
        double n1 = sc.nextDouble();
        System.out.print("Second number: ");
        double n2 = sc.nextDouble();
        System.out.print("Third number: ");
        double n3 = sc.nextDouble();
 
        if (n3 == n1 * n2) {
            System.out.println(" The third one is equal to the product of the first two.");
        } else {
            System.out.println("The third one is not equal to the product of the first two");
        }
 
        if (n2 == 0) {
            System.out.println("Division calculation cannot be performed when the second number is 0.");
        } else {
            if (n3 == n1 / n2) {
                System.out.println("The third one is equal to the division of the first two");
            } else {
                System.out.println("The third one is not equal to the division of the first two.");
            }
 
            if (n3 == n1 % n2) {
                System.out.println("The third one is equal from the module of the other two");
            } else {
                System.out.println("The third one is not equal to the module of the other two");
            }
        }
 
        sc.close();
    }
}