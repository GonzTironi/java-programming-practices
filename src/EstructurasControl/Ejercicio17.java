package EstructurasControl;
 
import java.util.Arrays;
import java.util.Scanner;
 
public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] N = new int[6];
 
        for (int i = 0; i < N.length; i++) {
            System.out.print("Enter the first number " + (i + 1) + ": ");
            N[i] = sc.nextInt();
        }
 
        int min = N[0];
        int max = N[0];
        for (int i = 1; i < N.length; i++) {
            if (N[i] < min) {
                min = N[i];
            }
            if (N[i] > max) {
                max = N[i];
            }
        }
 
        System.out.println("Smaller: " + min);
        System.out.println("Greater: " + max);
 
        Arrays.sort(N);
        System.out.println("From Smaller to Greater: " + Arrays.toString(N));
 
        System.out.print("From Greater to Smaller: [");
        for (int i = N.length - 1; i >= 0; i--) {
            System.out.print(N[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
 
        sc.close();
    }
}
