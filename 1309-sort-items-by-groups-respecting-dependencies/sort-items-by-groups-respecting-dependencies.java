import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign unique group ids to ungrouped items
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // Build graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < groupId; i++) groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupId];

        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemGraph.get(b).add(i);
                itemIndegree[i]++;
                if (group[b] != group[i]) {
                    groupGraph.get(group[b]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, groupId);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        // Bucket items by group, preserving item topological order
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < groupId; i++) groupItems.add(new ArrayList<>());
        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupItems.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int size) {
        List<Integer> order = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order.add(cur);
            for (int next : graph.get(cur)) {
                if (--indegree[next] == 0) queue.offer(next);
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }
}