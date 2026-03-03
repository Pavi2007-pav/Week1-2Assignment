// Program Name: BillCalculator
// Description: Calculates final bill amount including tax

import java.util.Scanner;

public class BillCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double itemPrice;
        double taxPercentage;
        double taxAmount;
        double finalBillAmount;

        System.out.print("Enter Item Price: ");
        itemPrice = input.nextDouble();

        System.out.print("Enter Tax Percentage: ");
        taxPercentage = input.nextDouble();

        taxAmount = (itemPrice * taxPercentage) / 100;
        finalBillAmount = itemPrice + taxAmount;

        System.out.println("Tax Amount: " + taxAmount);
        System.out.println("Final Bill Amount: " + finalBillAmount);

        input.close();
    }
}