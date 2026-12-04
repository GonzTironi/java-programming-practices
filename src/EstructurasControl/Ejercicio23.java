package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Write a word(\"fin\" to end): ");
        String word = sc.next();
 
        while (!word.equals("fin")) {
            String reversed = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reversed = reversed + word.charAt(i);
            }
            System.out.println("Reversed: " + reversed);
 
            System.out.print("Write another word(\"fin\" to end): ");
            word = sc.next();
        }
 
        System.out.println("Program End.");
        sc.close();
    }
}