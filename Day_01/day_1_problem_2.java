package Day_01;

import java.util.Scanner;

public class day_1_problem_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Is cargo hazardous? (Yes/No): ");
        String hazardous = sc.next();

        System.out.print("Is priority service selected? (Yes/No): ");
        String priority = sc.next();

        double rate = 0;

        if (zone == 'N') {
            rate = 12;
        } 
        else if (zone == 'S') {
            rate = 15;
        } 
        else if (zone == 'E') {
            rate = 18;
        } 
        else if (zone == 'W') {
            rate = 14;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous.equals("Yes")) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority.equals("Yes")) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total : Rs %.2f%n", total);

        sc.close();
    }
}
