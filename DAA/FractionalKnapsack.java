import java.util.*;

class Item {
    int weight;
    int profit;
    double ratio; // profit per unit weight

    Item(int weight, int profit) {
        this.weight = weight;
        this.profit = profit;
        this.ratio = (double) profit / weight;
    }
}

public class FractionalKnapsack {

    // Greedy solution
    public static double fractionalKnapsack(int W, Item[] items) {
        int n = items.length;

        // Step 1: Sort by profit/weight ratio (descending)
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalProfit = 0.0;
        int currentWeight = 0;

        System.out.println("\n--- Greedy Selection Order ---");
        for (Item item : items) {
            if (currentWeight + item.weight <= W) {
                // Take full item
                currentWeight += item.weight;
                totalProfit += item.profit;
                System.out.printf("Take full:  Weight=%d, Profit=%d, Ratio=%.2f%n",
                        item.weight, item.profit, item.ratio);
            } else {
                // Take fraction
                int remaining = W - currentWeight;
                double fraction = (double) remaining / item.weight;
                totalProfit += fraction * item.profit;
                System.out.printf("Take %.2f fraction: Weight=%d, Profit=%.2f, Ratio=%.2f%n",
                        fraction, remaining, fraction * item.profit, item.ratio);
                break;
            }
        }

        return totalProfit;
    }

    // === Main ===
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];

        System.out.println("Enter weight and profit for each item:");
        for (int i = 0; i < n; i++) {
            System.out.print("\nItem " + (i + 1) + " - Weight: ");
            int w = sc.nextInt();
            System.out.print("        Profit: ");
            int p = sc.nextInt();
            items[i] = new Item(w, p);
        }

        System.out.print("\nEnter knapsack capacity: ");
        int W = sc.nextInt();

        System.out.println("*******************************************");
        System.out.println("   FRACTIONAL KNAPSACK - GREEDY METHOD");
        System.out.println("*******************************************");

        double maxProfit = fractionalKnapsack(W, items);

        System.out.println("\nMaximum Profit: " + String.format("%.2f", maxProfit));

        sc.close();
    }
}