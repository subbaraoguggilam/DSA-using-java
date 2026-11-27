class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] dp = new int[budget + 1]; // dp[b] = max copies with total cost <= b

        for (int i = 0; i < n; i++) {
            int f = items[i][0], p = items[i][1];

            // count free copies granted by buying item i
            int g = 0;
            for (int j = 0; j < n; j++) {
                if (j != i && items[j][0] % f == 0) g++;
            }

            // first copy: 0/1 knapsack, value g + 1
            for (int b = budget; b >= p; b--) {
                dp[b] = Math.max(dp[b], dp[b - p] + g + 1);
            }
            // extra copies: unbounded knapsack, value 1
            for (int b = p; b <= budget; b++) {
                dp[b] = Math.max(dp[b], dp[b - p] + 1);
            }
        }
        return dp[budget];
    }
}