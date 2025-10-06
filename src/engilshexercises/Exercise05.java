package engilshexercises;

import java.util.Scanner;

public class Exercise05 {

	public static void main(String[] args) {
		// Definition of the variables
		double weight;
		double height;
		double bmi;
		// Start the Scanner
		Scanner reader = new Scanner(System.in);
		// Ask the user for their weight in kilograms
		System.out.print("Enter weight (kg): ");
		// Read the value entered by the user
		weight = reader.nextDouble();
		// Ask the user for their height in meters
		System.out.print("Enter height (m): ");
		// Read the value entered by the user
		height = reader.nextDouble();
		// Calculation of the bmi
		bmi = weight / (height * height);
		// Display the results of the bmi's calculation
		System.out.println("Your BMI is: " + bmi);
		// Close the Scanner
		reader.close();
	}

}