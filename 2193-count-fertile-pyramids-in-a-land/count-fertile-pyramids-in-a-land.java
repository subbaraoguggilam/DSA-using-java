class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int total = 0;

        // Pyramids: apex at top, process from bottom row upward
        int[] below = new int[n];
        for (int i = m - 1; i >= 0; i--) {
            int[] cur = new int[n];
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    cur[j] = 0;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    cur[j] = 1;
                } else {
                    cur[j] = Math.min(below[j - 1], Math.min(below[j], below[j + 1])) + 1;
                }
                total += Math.max(0, cur[j] - 1);
            }
            below = cur;
        }

        // Inverse pyramids: apex at bottom, process from top row downward
        int[] above = new int[n];
        for (int i = 0; i < m; i++) {
            int[] cur = new int[n];
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    cur[j] = 0;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    cur[j] = 1;
                } else {
                    cur[j] = Math.min(above[j - 1], Math.min(above[j], above[j + 1])) + 1;
                }
                total += Math.max(0, cur[j] - 1);
            }
            above = cur;
        }

        return total;
    }
}