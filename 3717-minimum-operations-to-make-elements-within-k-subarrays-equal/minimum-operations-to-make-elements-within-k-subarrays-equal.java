import java.util.*;

class Solution {
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;

        // coordinate compression
        int[] vals = nums.clone();
        Arrays.sort(vals);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || vals[i] != vals[i - 1]) vals[m++] = vals[i];
        }
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(vals, 0, m, nums[i]) + 1; // 1-based
        }

        long[] cnt = new long[m + 1];
        long[] sum = new long[m + 1];
        int LOG = Integer.highestOneBit(m);
        int kth = (x + 1) / 2;

        int W = n - x + 1;
        long[] cost = new long[W];
        long S = 0;

        for (int i = 0; i < n; i++) {
            // add nums[i]
            for (int p = rank[i]; p <= m; p += p & -p) {
                cnt[p]++;
                sum[p] += nums[i];
            }
            S += nums[i];

            // remove nums[i - x]
            if (i >= x) {
                int o = i - x;
                for (int p = rank[o]; p <= m; p += p & -p) {
                    cnt[p]--;
                    sum[p] -= nums[o];
                }
                S -= nums[o];
            }

            if (i >= x - 1) {
                // find kth smallest via BIT descent
                int pos = 0;
                long c0 = 0, s0 = 0;
                for (int pw = LOG; pw > 0; pw >>= 1) {
                    int np = pos + pw;
                    if (np <= m && c0 + cnt[np] < kth) {
                        pos = np;
                        c0 += cnt[np];
                        s0 += sum[np];
                    }
                }
                long v = vals[pos]; // median value (index pos+1, 1-based)
                cost[i - x + 1] = v * c0 - s0 + (S - s0) - v * (x - c0);
            }
        }

        // DP
        final long INF = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1]; // j = 0 -> all zeros
        for (int j = 1; j <= k; j++) {
            long[] cur = new long[n + 1];
            Arrays.fill(cur, INF);
            for (int i = x; i <= n; i++) {
                long best = cur[i - 1];
                if (prev[i - x] < INF) {
                    best = Math.min(best, prev[i - x] + cost[i - x]);
                }
                cur[i] = best;
            }
            prev = cur;
        }
        return prev[n];
    }
}