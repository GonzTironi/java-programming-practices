package EstructurasControl;

import java.util.Scanner;

public class Ejercicio13 {
	public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
       System.out.print("Enter a integer Number: ");
       int N=sc.nextInt();
       
       if (N%2 == 0) {
    	   System.out.println (N + " Is pair");
       }
       else { 
    	   System.out.println (N  + " Is not pair");
       }
} }