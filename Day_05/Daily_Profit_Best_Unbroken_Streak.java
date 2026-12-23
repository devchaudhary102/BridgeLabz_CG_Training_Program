package Day_05;

public class Daily_Profit_Best_Unbroken_Streak {
    public static void main(String[] args) {
        int[] Profits = {-2, 1, -3, 4, -1, 2, 1, -5};
        int curr = Profits[0];
        int maxS = Profits[0];

        for (int i = 1; i < Profits.length; i++) {
            curr = Math.max(Profits[i], curr + Profits[i]);
            maxS = Math.max(maxS, curr);
        }

        System.out.println("Best Unbroken Streak Total: " + maxS);
    }
}
