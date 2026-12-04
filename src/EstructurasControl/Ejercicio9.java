package EstructurasControl;

import java.util.Scanner;

public class Ejercicio9 {
	public static void main(String[] args) {
        int [] N = new int [100];
        for (int I = 0; I < N.length; I++) {
        	N[I] = I + 1;
        }
        
        int sum = 0;
        for (int I = 0; I < N.length; I++) {
        	sum+= N[I];
        }
        double average = sum / 100;
        
        System.out.println("Sum of Numbers: " + sum);
        System.out.println("Average of Numbers: " + average);
} }