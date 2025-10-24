package week3;
import java.util.Scanner;

public class averageWithholdingCalculator {
	// this method calculates the withhold amount for one week
	// based on the users income and the given tax rate brackets
	private static double computeWithholding(double income) {
        double rate;
        //determines tax rate based on weekly income range
        if (income < 500.0) {
            rate = 0.10; // 10% tax rate for under $500
        } else if (income < 1500.0) {
            rate = 0.15; // 15% tax rate for $500 to $1499
        } else if (income < 2500.0) {
            rate = 0.20; // 20% tax rate for $1500 to $2499
        } else {
            rate = 0.30; // 30% tax rate for anything $2500 and more
        }
        // Return the calculated withholding amount for the given income
        return income * rate;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for the user input 

        System.out.print("How many weeks of income will you enter? ");
        int weeks;
        // Vaidating the user entered a valid number of weeks
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a whole number of weeks.");
            return; // Exits program if invalid input
        }
        weeks = sc.nextInt();
        // makes sure the number of weeks is positive
        if (weeks <= 0) {
            System.out.println("Invalid number of weeks. Must be >= 1.");
            return; // Exists if its not valid
        }

        double totalWithholding = 0.0; // Keeping track of total withholdings over all weeks

        // Loop to process income for each week
        for (int i = 1; i <= weeks; i++) {
            System.out.print("Enter income for week " + i + ": ");
            // Validating that the input was a number
            if (!sc.hasNextDouble()) {
                System.out.println("Invalid income. Please enter a numeric value.");
                return; // Exists if its not valid
            }
            double income = sc.nextDouble();
            // Making sure the input will be positive
            if (income < 0.0) {
                System.out.println("Income cannot be negative.");
                return; 
            }

            // Calculating this weeks withholdings  
            double withholding = computeWithholding(income);
            // Adding this weeks withholding to the total
            totalWithholding += withholding;

            
        }

        // Calculating average weekly withholding
        double average = totalWithholding / weeks;
        // Displaying final average withholding 
        System.out.printf("%nAverage weekly tax withholding: $%.2f%n", average);
    }
}
