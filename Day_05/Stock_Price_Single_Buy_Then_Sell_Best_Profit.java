package Day_05;

public class Stock_Price_Single_Buy_Then_Sell_Best_Profit {
    public static void main(String[] args) {
        int[] prices = {70, 15, 50, 30, 65, 40};
        int lowest = prices[0];
        int bestProfit = 0;
        int bestBuy = -1;
        int bestSell = -1;

        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - lowest;

            if (profit > bestProfit) {
                bestProfit = profit;
                bestBuy = lowest;
                bestSell = prices[i];
            }

            if (prices[i] < lowest) {
                lowest = prices[i];
            }
        }

        if (bestProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + bestProfit
                    + " (Buy @ Rs " + bestBuy + ", Sell @ Rs " + bestSell + ")");
        } else {
            System.out.println("No Profit");
        }
    }
}