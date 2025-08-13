import java.util.Scanner;

public class CaloriesCalculator {

    public static double calculateBMR(double weight, double height, int age, String gender) {
        if (gender.equalsIgnoreCase("male")) {
            return 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age);
        } else {
            return 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age);
        }
    }

    public static double applyActivityMultiplier(double bmr, String activityLevel) {
        switch (activityLevel.toLowerCase()) {
            case "light":
                return bmr * 1.375;
            case "moderate":
                return bmr * 1.55;
            case "active":
                return bmr * 1.725;
            default:
                return bmr * 1.2; // sedentary
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter gender (Male/Female): ");
        String gender = sc.next();

        System.out.print("Enter activity level (Sedentary/Light/Moderate/Active): ");
        String activity = sc.next();

        System.out.print("Enter goal (Maintain/Lose/Gain): ");
        String goal = sc.next();

        double bmr = calculateBMR(weight, height, age, gender);
        double calories = applyActivityMultiplier(bmr, activity);

        if (goal.equalsIgnoreCase("lose")) {
            calories -= 500;
        } else if (goal.equalsIgnoreCase("gain")) {
            calories += 500;
        }

        System.out.printf("Your daily calorie requirement: %.2f kcal%n", calories);
        sc.close();
    }
}
