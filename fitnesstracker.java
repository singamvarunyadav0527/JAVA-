package JAVAPROJECT;
import java.util.*;

public class SmartFitnessTracker {

    static void readSteps(int steps[]) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < steps.length; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            steps[i] = sc.nextInt();
        }
    }

    static double calculateCalories(int steps[], double factor) {
        double totalCalories = 0;
        for (int step : steps) {
            totalCalories += step * factor / 1000;
        }
        return totalCalories;
    }

    static double findAverageSteps(int steps[]) {
        int total = 0;
        for (int s : steps)
            total += s;
        return (double) total / steps.length;
    }

    static int findBestDay(int steps[]) {
        int bestDay = 0;
        for (int i = 1; i < steps.length; i++) {
            if (steps[i] > steps[bestDay]) {
                bestDay = i;
            }
        }
        return bestDay + 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of days to track: ");
        int n = sc.nextInt();

        int steps[] = new int[n];
        readSteps(steps);

        double factor = 0.035 + (0.015 * rand.nextDouble());
        System.out.printf("Random calorie factor: %.3f%n", factor);

        double totalCalories = calculateCalories(steps, factor);
        double avgSteps = findAverageSteps(steps);
        int bestDay = findBestDay(steps);

        System.out.println("\n--- Fitness Summary ---");
        System.out.printf("Average Steps: %.2f%n", avgSteps);
        System.out.printf("Total Calories Burned: %.2f kcal%n", totalCalories);
        System.out.println("Best Day: Day " + bestDay + " with " + steps[bestDay - 1] + " steps");
    }
}
