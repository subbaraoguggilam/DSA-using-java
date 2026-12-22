class Solution {
    private char[] a, b;
    private boolean[][][] failed;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        failed = new boolean[a.length + 1][b.length + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == a.length && j == b.length) {
            return diff == 0;
        }
        if (failed[i][j][diff + 1000]) {
            return false;
        }

        // Expand a number in s1
        if (diff <= 0 && i < a.length && isDigit(a[i])) {
            int num = 0;
            for (int k = i; k < a.length && isDigit(a[k]); k++) {
                num = num * 10 + (a[k] - '0');
                if (dfs(k + 1, j, diff + num)) return true;
            }
        }

        // Expand a number in s2
        if (diff >= 0 && j < b.length && isDigit(b[j])) {
            int num = 0;
            for (int k = j; k < b.length && isDigit(b[k]); k++) {
                num = num * 10 + (b[k] - '0');
                if (dfs(i, k + 1, diff - num)) return true;
            }
        }

        // Match letters
        if (diff < 0) {
            if (i < a.length && !isDigit(a[i]) && dfs(i + 1, j, diff + 1)) return true;
        } else if (diff > 0) {
            if (j < b.length && !isDigit(b[j]) && dfs(i, j + 1, diff - 1)) return true;
        } else if (i < a.length && j < b.length && !isDigit(a[i]) && a[i] == b[j]) {
            if (dfs(i + 1, j + 1, 0)) return true;
        }

        failed[i][j][diff + 1000] = true;
        return false;
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }
}