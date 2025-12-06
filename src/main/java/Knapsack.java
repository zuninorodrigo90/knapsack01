import java.util.*;

public class Knapsack {

    public static class Result {
        public int maxValue;
        public List<Integer> items;

        public Result(int maxValue, List<Integer> items) {
            this.maxValue = maxValue;
            this.items = items;
        }
    }

    // DP bottom-up
    public static Result solve(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        // Fill table
        for (int i = 1; i <= n; i++) {
            int w = weights[i - 1];
            int v = values[i - 1];

            for (int cap = 0; cap <= capacity; cap++) {
                dp[i][cap] = dp[i - 1][cap]; // not taking item

                if (w <= cap) {
                    dp[i][cap] = Math.max(dp[i][cap], dp[i - 1][cap - w] + v);
                }
            }
        }

        // Reconstruction of selected items
        List<Integer> selected = new ArrayList<>();
        int cap = capacity;

        for (int i = n; i > 0; i--) {
            if (dp[i][cap] != dp[i - 1][cap]) {
                selected.add(i - 1);
                cap -= weights[i - 1];
            }
        }

        return new Result(dp[n][capacity], selected);
    }
}
