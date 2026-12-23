class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];   // stores (last index + 1), 0 means not seen
        long cur = 0;               // appeal of substrings ending at i
        long total = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i + 1 - last[c];
            total += cur;
            last[c] = i + 1;
        }

        return total;
    }
}