// 5. Daily Profit Best Unbroken Streak Total
// Scenario
// Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
// Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
// 1. Extend or Restart: Choose max(current day alone, running streak + current day).
// 2. Peak Total: Save and print the maximum unbroken streak total.
// Problem Requirement
// Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
// Sample Input


// Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
// Sample Output


// Best Unbroken Streak Total: 6
public class DailyProfit {
    public static void main(String[] args) {
        int[] dailyProfitLoss = {-2, 1, -3, 4, -1, 2, 1, -5};
        int maxStreakTotal = findMaxUnbrokenStreak(dailyProfitLoss);
        System.out.println("Best Unbroken Streak Total: " + maxStreakTotal);
    }

    public static int findMaxUnbrokenStreak(int[] dailyProfitLoss) {
        int maxStreakTotal = Integer.MIN_VALUE;
        int currentStreakTotal = 0;

        for (int profitLoss : dailyProfitLoss) {
            currentStreakTotal = Math.max(profitLoss, currentStreakTotal + profitLoss);
            maxStreakTotal = Math.max(maxStreakTotal, currentStreakTotal);
        }

        return maxStreakTotal;
    }
}
