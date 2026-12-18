class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            P[i] = P[i - 1] + nums[i - 1];
            C[i] = C[i - 1] + cost[i - 1];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) {
                long cand = dp[l]
                        + P[r] * (C[r] - C[l])
                        + (long) k * (C[n] - C[l]);
                if (cand < dp[r]) dp[r] = cand;
            }
        }
        return dp[n];
    }
}