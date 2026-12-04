package EstructurasControl;
 
public class Ejercicio21 {
    public static void main(String[] args) {
        int[][] table = new int[10][10];
        int counter = 1;
 
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                table[row][col] = counter;
                counter++;
            }
        }
 
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                System.out.printf("%4d", table[row][col]);
            }
            System.out.println();
        }
    }
}