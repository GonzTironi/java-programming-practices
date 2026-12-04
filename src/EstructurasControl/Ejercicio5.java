package EstructurasControl;

import java.util.Scanner;

public class Ejercicio5 {
	public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Input 1° number: ");
        int n1 = sc.nextInt ();
        
        System.out.print("Input 2° number: ");
        int n2 = sc.nextInt ();
        
        if (n1 > n2) {
        	System.out.println("The greater number is n1: " + n1);
        } else if (n2 > n1) {
        	System.out.println("The greater number is n2: " + n2);
        } else {
        	System.out.println("Both number are equal");
        }
} }