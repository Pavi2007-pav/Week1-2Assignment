// Program Name: SimpleInterestCalculator
// Description: This program calculates Simple Interest

import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare variables
        double principalAmount;
        double rateOfInterest;
        double timePeriod;
        double simpleInterest;

        // Taking user input
        System.out.print("Enter Principal Amount: ");
        principalAmount = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rateOfInterest = input.nextDouble();

        System.out.print("Enter Time Period (in years): ");
        timePeriod = input.nextDouble();

        // Calculate Simple Interest
        simpleInterest = (principalAmount * rateOfInterest * timePeriod) / 100;

        // Display result
        System.out.println("Simple Interest: " + simpleInterest);

        input.close();
    }
}