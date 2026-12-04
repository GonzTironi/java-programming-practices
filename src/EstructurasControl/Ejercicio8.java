package EstructurasControl;

import java.util.Scanner;

public class Ejercicio8 {
	public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int N = 0;
        
        do {
        	System.out.print("Enter a positive Integer Number: ");
        	if (sc.hasNextInt()) {
        		N = sc.nextInt();
        		if (N <= 0) {
        		System.out.println ("Need to be greater than 0");
        } }
        	else { 
        		System.out.println("That numer is not integer");
        		sc.next();
        	} }
        	while (N <= 0);
        	int  digits = 0;
        	int temp = N;
        	while (temp > 0) {
        		temp = temp / 10;
        		digits++;
        	}
        	if (digits == 1) {
        		System.out.println("The number " + N + " Have 1 digit");
        	} else {
        		System.out.println("The number " + N + " Have " + digits + " digits");
        	}
        	sc.close();      }
}