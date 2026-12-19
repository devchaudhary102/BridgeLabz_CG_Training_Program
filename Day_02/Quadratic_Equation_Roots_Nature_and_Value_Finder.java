package Day_02;

import java.util.Scanner;

public class Quadratic_Equation_Roots_Nature_and_Value_Finder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        if (a == 0) {
            System.out.println("Error: a must not be zero.");
            scanner.close();
            return;
        }

        double discriminant = b * b - 4 * a * c;
        System.out.printf("Discriminant: %.2f | ", discriminant);

        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            double repeatedRoot = -b / (2 * a);

            System.out.println("Nature: One Real Repeated Root");
            System.out.printf("Repeated Root: %.2f%n", repeatedRoot);
        } else {
            System.out.println("Nature: Complex (No Real Roots)");
        }

        scanner.close();
    }
}
