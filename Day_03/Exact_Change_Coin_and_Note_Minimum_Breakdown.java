package Day_03;

import java.util.Scanner;

public class Exact_Change_Coin_and_Note_Minimum_Breakdown {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int paid = scanner.nextInt();
        int fare = scanner.nextInt();
        int change = paid - fare;

        int[] notes= {500,200,100,50,20,10,5,2,1};

        System.out.println("Change Owed: " + change);

        boolean first = true;
        for (int note : notes) {
            int count = change/note;
            change = change%note;

            if (count > 0) {
                if (!first) {
                    System.out.print(" | ");
                }
                System.out.print(note + "x" + count);
                first = false;
            }
        }
        System.out.println();
        scanner.close();
    }
}

