package Day_02;

import java.util.Scanner;

public class Hotel_Room_Tariff_With_Season_Weekend_Breakfast_Rules {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char room = scanner.next().charAt(0);
        int nights = scanner.nextInt();
        boolean peakSeason = scanner.next().equals("Yes");
        boolean weekend = scanner.next().equals("Yes");
        boolean breakfast = scanner.next().equals("Yes");

        double baseRate;
        if (room == 'S' || room == 's') {
            baseRate = 2500;
        } 
        else if (room == 'D' || room == 'd') {
            baseRate = 4000;
        } 
        else if (room == 'U' || room == 'u') {
            baseRate = 7000;
        } 
        else {
            System.out.println("Invalid room type.");
            scanner.close();
            return;
        }

        if (peakSeason) {
            baseRate = baseRate + (baseRate * 25 / 100);
        }
        if (weekend) {
            baseRate = baseRate + 500;
        }
        if (breakfast) {
            baseRate = baseRate + 350;
        }

        double total = baseRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", baseRate);
        System.out.printf("%d-Night Total : Rs %.2f%n", nights, total);

        scanner.close();
    }
}
