
class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;

            if (check(nums, n, k)) {
                ans += k;
            }
        }

        return ans;
    }

    private boolean check(int[] nums, int n, int k) {
        int prevMax = 0;

        for (int start = 0; start < n; start += k) {
            int desc = 0;
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;

            for (int j = 0; j < k; j++) {
                int cur = nums[start + j];
                int nxt = nums[start + (j + 1) % k];

                if (cur > nxt) {
                    desc++;
                    if (desc > 1) return false;
                }

                if (cur < mn) mn = cur;
                if (cur > mx) mx = cur;
            }

            if (mn < prevMax) return false;

            prevMax = mx;
        }

        return true;
    }
}
