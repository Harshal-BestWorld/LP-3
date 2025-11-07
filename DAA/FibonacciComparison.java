import java.util.Scanner;

public class FibonacciComparison {
    private static long recSteps = 0;

    private static long fibRec(int n) {
        recSteps++;  // Each recursive call = 1 step
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    private static long[] fibIter(int n) {
        if (n <= 0) return new long[]{0, 1};
        if (n == 1) return new long[]{1, 2};
        
        long a = 0, b = 1;
        long steps = 2;

        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
            steps++;
        }
        return new long[]{b, steps};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
            return;
        }

        
        recSteps = 0;

       
        long recResult = fibRec(n);
        long[] iter = fibIter(n);

        
        System.out.println("\nFibonacci(" + n + ")");
        System.out.println("Recursive → " + recResult + " (Steps: " + recSteps + ")");
        System.out.println("Iterative → " + iter[0] + " (Steps: " + iter[1] + ")");

        sc.close();
    }
}