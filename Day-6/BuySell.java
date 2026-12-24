// 7. Stock Price Single Buy-Then-Sell Best Profit
// Scenario
// Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
// Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
// 1. Buy Before Sell: Always update minimum price seen strictly up to today.
// 2. Output: Print best profit and buy/sell prices.
// Problem Requirement
// Find the maximum profit from one buy followed by one later sell across 6 daily prices.
// Sample Input


// Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
// Sample Output


// Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)



public class BuySell {
    public static void main(String[] args) {
        int[] dailyPrices = {70, 15, 50, 30, 65, 40};
        findBestTrade(dailyPrices);
    }

    public static void findBestTrade(int[] dailyPrices) {
        int minPrice = dailyPrices[0];
        int maxProfit = 0;
        int buyDay = 0;
        int sellDay = 0;

        for (int i = 1; i < dailyPrices.length; i++) {
            if (dailyPrices[i] < minPrice) {
                minPrice = dailyPrices[i];
                buyDay = i;
            }
            int currentProfit = dailyPrices[i] - minPrice;
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                sellDay = i;
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit + " (Buy @ Rs " + dailyPrices[buyDay] + ", Sell @ Rs " + dailyPrices[sellDay] + ")");
    }
}
