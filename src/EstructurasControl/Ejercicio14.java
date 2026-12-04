package EstructurasControl;

import java.util.Scanner;

public class Ejercicio14 {
	public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
     System.out.print("Enter a Integer Number: ");
     int N = sc.nextInt();
     
     if (N % 10 == 0) {
    	 System.out.println (N + " Is a multiple of 10");
     }
     else {
    	 System.out.println (N + " Is not multiple of 10");
    	 }
     }
  }