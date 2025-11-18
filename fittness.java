/*ASSIGNMENT 2.2
bronal ezekiel nyangweso
Adm no:: S10-4554-2023
*/
import java.util.Scanner;

public class Fitness{

    // Method to determine fitness level
    public static String getFitnessLevel(int steps) {
        if (steps >= 10000) {
            return "Excellent";
        } else if (steps >= 7000 && steps<10000) {
            return "Good";
        } else if (steps >= 4000 && steps<7000) {
            return "Average";
        } else {
            return "Poor";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your steps for today: ");
        int steps = input.nextInt();

        String level = getFitnessLevel(steps);

        System.out.println("Your fitness level: " + level);
    }
}
