package EstructurasControl;

import java.util.Scanner;

public class Ejercicio7 {
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
       System.out.print("Enter a day of the week: ");
       String day = sc.nextLine().trim().toLowerCase();
       
       switch (day) {
       case "monday":
       case "tuesday":
       case "wednesday":
       case "thursday":
       case "friday":
           System.out.println(day + " is a workday");
           break;
       case "saturday":
       case "sunday":
           System.out.println(day + " is not a workday");
           break;
       default:
           System.out.println("That's not a day of the week");
       }
} }