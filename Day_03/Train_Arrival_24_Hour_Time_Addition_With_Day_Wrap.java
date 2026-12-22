package Day_03;

import java.util.Scanner;

public class Train_Arrival_24_Hour_Time_Addition_With_Day_Wrap {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter departure time (HH:MM):");
        String dep = scanner.nextLine().trim();

        String[] parts = dep.split(":");

        System.out.println("Enter journey duration in minutes:");
        int duration = scanner.nextInt();

        int hour = Integer.parseInt(parts[0]);
        int min = Integer.parseInt(parts[1]);

        int total = (hour * 60) + min + duration;

        int days = total / 1440;
        int remainMin = total % 1440;

        int hour1 = remainMin / 60;
        int remainMin2 = remainMin % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",hour1, remainMin2, days);

        scanner.close();
    }
}

