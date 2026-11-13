class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] dq = new int[n];
        int bot = 0, top = 0; // records live in dq[bot..top-1]; dq[top-1] is the smallest index
        long cost = 0, ans = 0;
        int r = n - 1;

        for (int l = n - 1; l >= 0; l--) {
            while (top > bot && nums[dq[top - 1]] <= nums[l]) {
                int i = dq[--top];
                int next = (top > bot) ? dq[top - 1] : r + 1;
                cost += (long) (nums[l] - nums[i]) * (next - i);
            }
            dq[top++] = l;

            while (cost > k) {
                cost -= nums[dq[bot]] - nums[r];
                if (dq[bot] == r) bot++;
                r--;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}