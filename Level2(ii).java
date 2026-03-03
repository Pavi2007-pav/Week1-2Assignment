// Program Name: TimeConverter
// Description: Converts total seconds into hours, minutes, and seconds

import java.util.Scanner;

public class TimeConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int totalSeconds;
        int hours;
        int minutes;
        int remainingSeconds;

        System.out.print("Enter total seconds: ");
        totalSeconds = input.nextInt();

        hours = totalSeconds / 3600;
        minutes = (totalSeconds % 3600) / 60;
        remainingSeconds = totalSeconds % 60;

        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + remainingSeconds);

        input.close();
    }
}