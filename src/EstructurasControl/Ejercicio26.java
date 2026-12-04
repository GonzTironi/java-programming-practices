package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        String password = "pass123";
        int attempts = 0;
        boolean correct = false;
 
        while (attempts < 3 && !correct) {
            System.out.print("Enter the password: ");
            String input = sc.nextLine();
 
            if (input.equals(password)) {
                correct = true;
            } else {
                attempts++;
                System.out.println("Wrong password! temaining attemps: " + (3 - attempts));
            }
        }
 
        if (correct) {
            System.out.println("Congratulation enter please!");
        } else {
            System.out.println("You have run out of attempts.");
        }
 
        sc.close();
    }
}