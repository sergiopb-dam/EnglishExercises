package engilshexercises;

import java.util.Scanner;

public class Exercise01 {

	public static void main(String[] args) {
		// Definition of the variables
		double price;
		double tax;
		double newPrice;
		// Start of the Scanner
		Scanner reader = new Scanner(System.in);
		// Display the title
		System.out.println("PRICE CALCULATOR WITH TAX");
		// Ask the user for the base price
		System.out.println("Enter the base price: ");
		// Read the price entered by the user
		price = reader.nextDouble();
		// Ask the user for the tax percentage
		System.out.println("Enter the tax percentage: ");
		// Read the tax entered by the user
		tax = reader.nextDouble();
		// Calculation of the new price
		newPrice = price * (1 + tax / 100);
		// Display the final price
		System.out.println("The price including tax is: " + newPrice);
		// Close the Scanner
		reader.close();
	}

}