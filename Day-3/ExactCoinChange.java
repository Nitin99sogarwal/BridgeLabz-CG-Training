// 13. Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// 1. Change Owed: Paid amount minus ticket fare.
// 2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input

// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output

// Change Owed: Rs 1363
// 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1

import java.util.Scanner;

public class ExactCoinChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Paid Amount: ");
        int paidAmount = sc.nextInt(); // Paid amount
        System.out.print("Enter Ticket Fare: ");
        int ticketFare = sc.nextInt(); // Ticket fare

        int changeOwed = paidAmount - ticketFare;

        System.out.println("Change Owed: Rs " + changeOwed);

        int[] denominations = { 500, 200, 100, 50, 20, 10, 5, 2, 1 };
        int[] counts = new int[denominations.length];

        for (int i = 0; i < denominations.length; i++) {
            counts[i] = changeOwed / denominations[i];
            changeOwed %= denominations[i];
        }

        for (int i = 0; i < denominations.length; i++) {
            if (counts[i] > 0) {
                System.out.print(denominations[i] + "x" + counts[i] + " | ");
            }
        }
    }
}
