package engilshexercises;

import java.util.Scanner;

public class Exercise03 {

	public static void main(String[] args) {
		// Definition of the variables
		double length;
		double height;
		double area;
		double perimeter;
		// Start of the Scanner		
		Scanner reader = new Scanner(System.in);
		// Ask the user for the length of the rectangle
		System.out.println("Introduce the length of the rectangle: ");
		// Read the length entered by the user
		length = reader.nextDouble();
		// Ask the user for the height
		System.out.println("Introduce the height of the rectangle: ");
		// Read the height entered by the user
		height = reader.nextDouble();
		// Calculation of the rectangle's area
		area = length * height;
		// Calculation of the rectangle's height
		perimeter = 2 * (length + height);
		// Display the results to the user
		System.out.println("The area of the rectangle is: " + area);
		System.out.println("The perimeter of the rectangle is: " + perimeter);
		// Close the Scanner
		reader.close();
	}

}