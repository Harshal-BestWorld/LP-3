import java.util.Scanner;

public class ZeroOneKnapsackDP {

    public static int knapsack(int[] weights, int[] profits, int W, int n) {
        int[][] dp = new int[n + 1][W + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= W; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        profits[i - 1] + dp[i - 1][w - weights[i - 1]],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Display DP table
        System.out.println("\n--- DP Table ---");
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                System.out.printf("%4d", dp[i][w]);
            }
            System.out.println();
        }

        // Return maximum profit
        return dp[n][W];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weights = new int[n];
        int[] profits = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nItem " + (i + 1) + " Weight: ");
            weights[i] = sc.nextInt();
            System.out.print("Item " + (i + 1) + " Profit: ");
            profits[i] = sc.nextInt();
        }

        System.out.print("\nEnter Knapsack Capacity: ");
        int W = sc.nextInt();

        int maxProfit = knapsack(weights, profits, W, n);

        System.out.println("\n======================================");
        System.out.println("     0-1 KNAPSACK - DP SOLUTION");
        System.out.println("======================================");
        System.out.println("Maximum Profit: " + maxProfit);

        sc.close();
    }
}
