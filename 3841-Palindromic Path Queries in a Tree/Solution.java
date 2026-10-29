import java.util.*;

class Solution {
    int[] bit;
    int N;

    void upd(int i, int v) {
        for (i++; i <= N + 1; i += i & -i) bit[i] ^= v;
    }

    int qry(int i) {
        int r = 0;
        for (i++; i > 0; i -= i & -i) r ^= bit[i];
        return r;
    }

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        N = n;
        bit = new int[n + 2];

        List<Integer>[] g = new ArrayList[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
        for (int[] e : edges) {
            g[e[0]].add(e[1]);
            g[e[1]].add(e[0]);
        }

        int LOG = 1;
        while ((1 << LOG) <= n) LOG++;
        int[][] up = new int[LOG][n];
        int[] depth = new int[n], tin = new int[n], tout = new int[n];
        int[] base = new int[n]; // root-to-node parity mask (initial)
        char[] cs = s.toCharArray();

        // iterative DFS
        int[] stack = new int[n];
        int[] idx = new int[n];
        int sp = 0, timer = 0;
        stack[sp++] = 0;
        up[0][0] = 0;
        base[0] = 1 << (cs[0] - 'a');
        tin[0] = timer++;
        while (sp > 0) {
            int u = stack[sp - 1];
            if (idx[u] < g[u].size()) {
                int v = g[u].get(idx[u]++);
                if (v == up[0][u] && u != 0) continue;
                if (u == 0 && v == 0) continue;
                up[0][v] = u;
                depth[v] = depth[u] + 1;
                base[v] = base[u] ^ (1 << (cs[v] - 'a'));
                tin[v] = timer++;
                stack[sp++] = v;
            } else {
                tout[u] = timer - 1;
                sp--;
            }
        }

        for (int k = 1; k < LOG; k++)
            for (int v = 0; v < n; v++)
                up[k][v] = up[k - 1][up[k - 1][v]];

        List<Boolean> ans = new ArrayList<>();
        for (String q : queries) {
            String[] p = q.split(" ");
            if (p[0].equals("update")) {
                int u = Integer.parseInt(p[1]);
                char c = p[2].charAt(0);
                if (c != cs[u]) {
                    int d = (1 << (cs[u] - 'a')) ^ (1 << (c - 'a'));
                    cs[u] = c;
                    upd(tin[u], d);
                    upd(tout[u] + 1, d);
                }
            } else {
                int u = Integer.parseInt(p[1]), v = Integer.parseInt(p[2]);
                // LCA
                int a = u, b = v;
                if (depth[a] < depth[b]) { int t = a; a = b; b = t; }
                int diff = depth[a] - depth[b];
                for (int k = 0; k < LOG; k++)
                    if (((diff >> k) & 1) != 0) a = up[k][a];
                int lca;
                if (a == b) lca = a;
                else {
                    for (int k = LOG - 1; k >= 0; k--) {
                        if (up[k][a] != up[k][b]) {
                            a = up[k][a];
                            b = up[k][b];
                        }
                    }
                    lca = up[0][a];
                }
                int mu = base[u] ^ qry(tin[u]);
                int mv = base[v] ^ qry(tin[v]);
                int m = mu ^ mv ^ (1 << (cs[lca] - 'a'));
                ans.add(Integer.bitCount(m) <= 1);
            }
        }
        return ans;
    }
}