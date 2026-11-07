import java.util.*;

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length, m = tasks.length;
        int[] ans = new int[m];

        // Free servers: {weight, index}
        PriorityQueue<int[]> free = new PriorityQueue<>((a, b) ->
            a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        // Busy servers: {freeTime, weight, index}
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return Long.compare(a[0], b[0]);
            if (a[1] != b[1]) return Long.compare(a[1], b[1]);
            return Long.compare(a[2], b[2]);
        });

        for (int i = 0; i < n; i++) {
            free.offer(new int[]{servers[i], i});
        }

        long time = 0;
        for (int j = 0; j < m; j++) {
            // Task j enters the queue at second j
            time = Math.max(time, j);

            // If no server is free, jump to the earliest time one becomes free
            if (free.isEmpty()) {
                time = Math.max(time, busy.peek()[0]);
            }

            // Release all servers that have finished by 'time'
            while (!busy.isEmpty() && busy.peek()[0] <= time) {
                long[] s = busy.poll();
                free.offer(new int[]{(int) s[1], (int) s[2]});
            }

            // Assign the task to the best free server
            int[] s = free.poll();
            ans[j] = s[1];
            busy.offer(new long[]{time + tasks[j], s[0], s[1]});
        }

        return ans;
    }
}