class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') continue;

            // Already fed by a bucket on the left
            if (i > 0 && s[i - 1] == 'B') continue;

            // Prefer placing on the right
            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';
                count++;
            }
            // Otherwise place on the left
            else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                count++;
            }
            // No place to put a bucket
            else {
                return -1;
            }
        }
        return count;
    }
}