package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Write  a word: ");
        String word = sc.next();
 
        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
 
        sc.close();
    }
}