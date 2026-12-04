package EstructurasControl;
 
public class Ejercicio24 {
    public static void main(String[] args) {
        int rows = 10;
 
        for (int row = 1; row <= rows; row++) {
            for (int space = 0; space < rows - row; space++) {
                System.out.print(" ");
            }
            for (int star = 0; star < 2 * row - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}