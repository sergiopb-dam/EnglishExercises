package engilshexercises;

import java.util.Scanner;

public class Exercise06 {

	public static void main(String[] args) {
		// Definition of the variables
		int students;
		int teamSize;
		int teams;
		int remaining;
		// Start of the Scanner
		Scanner input = new Scanner(System.in);
		// Ask the user to enter the number of students
		System.out.print("Enter the number of students: ");
		// Read the number entered by the user
		students = input.nextInt();
		// Ask the user to enter the size of each team
		System.out.print("Enter the size of each team: ");
		// Read the size entered by the user
		teamSize = input.nextInt();
		// Calculation of the amount of teams
		teams = students / teamSize;
		// Calculation of the students without team
		remaining = students % teamSize;
		// Display the results to the user
		System.out.println("Teams formed: " + teams);
		System.out.println("Students without a team: " + remaining);
		// Close the Scanner
		input.close();
	}

}
