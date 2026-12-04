package EstructurasControl;

import java.util.Arrays;

public class Ejercicio11 {
	public static void main (String[] args) {
		int[] original = {1,2,3,4,5,6};
		int[] inverted = new int [original.length];
		
		for (int I = 0; I < original.length; I++) {
			inverted[I] = original [original.length -1 -I];
		}
		System.out.println("Original: " + Arrays.toString(original));
		System.out.println("Inverted: " + Arrays.toString(inverted));
	}
} 