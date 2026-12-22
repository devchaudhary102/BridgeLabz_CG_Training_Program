package Day_01;

import java.util.Scanner;

public class day_1_problem_3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Current Date: ");
        String date = scanner.nextLine().trim();
        String[] parts = date.split("-");

        if (parts.length != 3) {
            System.out.println("Invalid Date");
            scanner.close();
            return;
        }

        int day;
        int month;
        int year;

        try {
            day = Integer.parseInt(parts[0]);
            month = Integer.parseInt(parts[1]);
            year = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Date");
            scanner.close();
            return;
        }

        int days = 0;

        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 ||
            month == 12) {
            days = 31;
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        }
        else if (month == 2) {
            if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            } else {
                days = 28;
            }
        }
        else {
            System.out.println("Invalid Date");
            scanner.close();
            return;
        }

        if (day < 1 || day > days) {
            System.out.println("Invalid Date");
        }
        else {
            day++;

            if (day > days) {
                day = 1;
                month++;
            }

            if (month > 12) {
                month = 1;
                year++;
            }

            System.out.printf("Next Date: %02d-%02d-%04d%n",
                    day, month, year);
        }

        scanner.close();
    }
}
