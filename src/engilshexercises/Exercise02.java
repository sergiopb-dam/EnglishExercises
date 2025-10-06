package engilshexercises;

import java.time.Year;
import java.util.Scanner;

public class Exercise02 {

	public static void main(String[] args) {
		// Definition of the variables
		int age;
		int currentYear;
		int birthYear;
		// Start the Scanner
		Scanner reader = new Scanner(System.in);
		// Ask the user for their age
		System.out.println("Introduce your age: ");
		// Read the age entered by the user
		age = reader.nextInt();
		// Getting the current year value
		currentYear = Year.now().getValue();
		// Calculating the birth year
		birthYear = currentYear - age;
		// Display of the user's birth year
		System.out.println("You were born in " + birthYear + ".");
		// Close the Scanner
		reader.close();
	}

}