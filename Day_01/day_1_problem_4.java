package Day_01;

import java.util.Scanner;

public class day_1_problem_4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Time: ");
        String time = sc.nextLine().trim();

        String[] parts = time.split(":");

        if (parts.length != 2) {
            System.out.println("Invalid Time");
            sc.close();
            return;
        }

        
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid Time");
        } else {

            double hourAngle = (hour % 12) * 30 + minute * 0.5;
            double minuteAngle = minute * 6;

            double angle = Math.abs(hourAngle - minuteAngle);

            if (angle > 180) {
                angle = 360 - angle;
            }

            System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n",
                    time, angle);
        }

        sc.close();
    }
}
