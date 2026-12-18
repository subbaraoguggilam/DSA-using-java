class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) L[i] = L[i - 1] + 1;
            else L[i] = 2;
        }

        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) R[i] = R[i + 1] + 1;
            else R[i] = 2;
        }

        int ans = 0;
        for (int i = 0; i < n; i++) ans = Math.max(ans, L[i]);

        for (int i = 0; i < n; i++) {
            // change nums[i] to extend the run ending at i-1
            if (i >= 1) ans = Math.max(ans, L[i - 1] + 1);
            // change nums[i] to extend the run starting at i+1
            if (i + 1 < n) ans = Math.max(ans, R[i + 1] + 1);

            // change nums[i] to join the left and right runs
            if (i >= 1 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int left = 1;
                    if (i >= 2 && nums[i - 1] - nums[i - 2] == d) left = L[i - 1];
                    int right = 1;
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) right = R[i + 1];
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }
        return Math.min(ans, n);
    }
}