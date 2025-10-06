package engilshexercises;

import java.util.Scanner;

public class Exercise04 {

	public static void main(String[] args) {
		// Definition of the variables
		double valuePounds;
		double valueKilos;
		// Start the Scanner
		Scanner reader = new Scanner(System.in);
		// Ask the user for the value in pounds
		System.out.println("Introduce the value in pounds: ");
		// Read the value entered by the user
		valuePounds = reader.nextDouble();
		// Calculation of the value in kilograms
		valueKilos = valuePounds / 2.2;
		// Display the results of the value in kilograms
		System.out.println(valuePounds + " pounds = " + valueKilos + "kilograms");
		// Close the Scanner
		reader.close();
	}

}