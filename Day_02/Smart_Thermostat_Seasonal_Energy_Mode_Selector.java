package Day_02;

import java.util.Scanner;

public class Smart_Thermostat_Seasonal_Energy_Mode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().charAt(0);
        int temp = sc.nextInt();
        String seasonName;
        String mode;

        if (season == 'S' || season == 's') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
            } 
            else if (temp >= 23) {
                mode = "Eco Cool";
            } 
            else {
                mode = "Fan Only";
            }
        } 
        else {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
            } 
            else if (temp <= 22) {
                mode = "Eco Heat";
            } 
            else {
                mode = "Fan Only";
            }
        }
        System.out.println("Season: " + seasonName + " and Temp: " + temp + " C -> Mode: " + mode);
        sc.close();
    }

}
