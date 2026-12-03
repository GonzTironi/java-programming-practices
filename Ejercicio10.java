package EstructurasControl;

import java.util.Scanner;

public class Ejercicio10 {
	public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
      System.out.print ("write a sentence: ");
      String sentence = sc.nextLine();
      
      char[]chars1 = sentence.toCharArray();
      
      System.out.println("Option 1: ");
      for (int I=0;I< chars1.length;I++) {
    	  System.out.println ("Position " + I + ": " + chars1[I] + "");
      }
      sc.close();
} }