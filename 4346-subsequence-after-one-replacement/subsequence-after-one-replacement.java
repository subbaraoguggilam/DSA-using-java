class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        final int INF = Integer.MAX_VALUE / 2;

        // pre[i]: number of chars of t consumed to greedily match s[0..i-1]; INF if impossible
        int[] pre = new int[n + 1];
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j < m) {
                j++;
                pre[i + 1] = j;
            } else {
                for (int k = i + 1; k <= n; k++) pre[k] = INF;
                break;
            }
        }

        // Already a subsequence
        if (pre[n] <= m) return true;

        // suf[i]: largest start position p in t such that s[i..n-1] is a subsequence of t[p..m-1];
        // -INF if impossible
        int[] suf = new int[n + 1];
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j >= 0) {
                suf[i] = j;
                j--;
            } else {
                for (int k = i; k >= 0; k--) suf[k] = -INF;
                break;
            }
        }

        // Replace s[i]: need a free position in t between the prefix and suffix matches
        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}