package EstructurasControl;

import java.util.Scanner;

public class Ejercicio6 {
	public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int N;
        
        do {
        	System.out.print("Enter a number greater than or equal to 0: ");
        	N = sc.nextInt();
        	if (N < 0) {
        		System.out.println("The number must be 0 or greater. Try again.");
        	}
        } while (N < 0);
        System.out.println("The number is: " + N);
        sc.close();
        
} }