class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0, m2 = 0; // two largest absolute values
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v >= m1) {
                m2 = m1;
                m1 = v;
            } else if (v > m2) {
                m2 = v;
            }
        }
        return m1 * m2 * 100000L;
    }
}