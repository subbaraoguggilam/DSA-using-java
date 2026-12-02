class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression (halving)
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra != rb) parent[ra] = rb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        // Count characters per component (26 buckets each), only for roots
        int[][] count = new int[n][];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            if (count[root] == null) count[root] = new int[26];
            count[root][s.charAt(i) - 'a']++;
        }

        // Pointer to the current smallest unused letter per component
        int[] ptr = new int[n];

        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = find(i);
            int[] c = count[root];
            int j = ptr[root];
            while (c[j] == 0) j++;
            c[j]--;
            ptr[root] = j;
            sb.append((char) ('a' + j));
        }
        return sb.toString();
    }
}