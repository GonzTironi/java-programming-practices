package EstructurasControl;
 
import java.util.Scanner;
 
public class Ejercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Convert from Kg to:");
        System.out.println("1. Hectograms");
        System.out.println("2. Decagrams");
        System.out.println("3. Grams");
        System.out.println("4. Decigrams");
        System.out.println("5. Centigrams");
        System.out.println("6. Miligrams");
        System.out.print("Choose an option(1-6): ");
        int option = sc.nextInt();
 
        double factor = 0;
        String unit = "";
 
        switch (option) {
            case 1:
                factor = 10;
                unit = "hectograms";
                break;
            case 2:
                factor = 100;
                unit = "decagrams";
                break;
            case 3:
                factor = 1000;
                unit = "grams";
                break;
            case 4:
                factor = 10000;
                unit = "decigrams";
                break;
            case 5:
                factor = 100000;
                unit = "centigrams";
                break;
            case 6:
                factor = 1000000;
                unit = "miligrams";
                break;
            default:
                System.out.println("Option not valid.");
                sc.close();
                return;
        }
 
        System.out.print("Enter the value in Kg: ");
        double kg = sc.nextDouble();
 
        System.out.println(kg + " Kg = " + (kg * factor) + " " + unit);
 
        sc.close();
    }
}
