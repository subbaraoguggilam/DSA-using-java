import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        // Find start node: out - in == 1, else any node (Eulerian circuit)
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : degree.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        // Iterative Hierholzer's algorithm
        int[] path = new int[n + 1];
        int idx = n; // fill from the back to avoid reversing
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> next = graph.get(node);
            if (next != null && !next.isEmpty()) {
                stack.push(next.pop());
            } else {
                path[idx--] = node;
                stack.pop();
            }
        }

        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i][0] = path[i];
            result[i][1] = path[i + 1];
        }
        return result;
    }
}