package Day_05;

import java.util.Arrays;

public class Number_Line_Longest_Consecutive_Run_Spotter {
    public static void main(String[] args) {
        int[] badgeNumbers = {100, 4, 200, 1, 3, 2};
        Arrays.sort(badgeNumbers);

        int longestRun = 0;
        int currentRun = 0;

        for (int i = 0; i < badgeNumbers.length; i++) {
            if (i == 0) {
                currentRun = 1;
            } else {
                long difference = (long) badgeNumbers[i] - badgeNumbers[i - 1];
                if (difference == 0) {
                    continue;
                } else if (difference == 1) {
                    currentRun++;
                } else {
                    currentRun = 1;
                }
            }
            longestRun = Math.max(longestRun, currentRun);
        }

        System.out.println("Longest Consecutive Run Length: " + longestRun);
    }
}
