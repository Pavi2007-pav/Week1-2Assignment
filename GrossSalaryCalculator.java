// Program Name: GrossSalaryCalculator
// Description: Calculates gross salary including HRA and DA

import java.util.Scanner;

public class GrossSalaryCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double basicSalary;
        double hraPercentage = 20;
        double daPercentage = 10;
        double hraAmount;
        double daAmount;
        double grossSalary;

        System.out.print("Enter Basic Salary: ");
        basicSalary = input.nextDouble();

        hraAmount = (basicSalary * hraPercentage) / 100;
        daAmount = (basicSalary * daPercentage) / 100;

        grossSalary = basicSalary + hraAmount + daAmount;

        System.out.println("HRA: " + hraAmount);
        System.out.println("DA: " + daAmount);
        System.out.println("Gross Salary: " + grossSalary);

        input.close();
    }
}