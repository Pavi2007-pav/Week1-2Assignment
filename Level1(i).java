// Program Name: StudentMarksCalculator
// Description: This program calculates total and average marks of 3 subjects

import java.util.Scanner;

public class StudentMarksCalculator {
    public static void main(String[] args) {

        // Create Scanner object for input
        Scanner input = new Scanner(System.in);

        // Declare variables
        double subject1Marks;
        double subject2Marks;
        double subject3Marks;
        double totalMarks;
        double averageMarks;

        // Taking user input
        System.out.print("Enter marks for Subject 1: ");
        subject1Marks = input.nextDouble();

        System.out.print("Enter marks for Subject 2: ");
        subject2Marks = input.nextDouble();

        System.out.print("Enter marks for Subject 3: ");
        subject3Marks = input.nextDouble();

        // Calculating total and average
        totalMarks = subject1Marks + subject2Marks + subject3Marks;
        averageMarks = totalMarks / 3;

        // Display results
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Marks: " + averageMarks);

        input.close();
    }
}