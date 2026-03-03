// Program Name: TemperatureConverter
// Description: Converts Celsius temperature to Fahrenheit

import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare variables
        double temperatureInCelsius;
        double temperatureInFahrenheit;

        // Taking user input
        System.out.print("Enter temperature in Celsius: ");
        temperatureInCelsius = input.nextDouble();

        // Conversion formula
        temperatureInFahrenheit = (temperatureInCelsius * 9 / 5) + 32;

        // Display result
        System.out.println("Temperature in Fahrenheit: " + temperatureInFahrenheit);

        input.close();
    }
}