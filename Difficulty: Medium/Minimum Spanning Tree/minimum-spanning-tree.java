import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{0, 0});
        int total = 0;
        int edges = 0;

        while (!pq.isEmpty() && edges < n) {
            int[] curr = pq.poll();
            int u = curr[0];
            int w = curr[1];

            if (visited[u]) continue;

            visited[u] = true;
            total += w;
            edges++;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int weight = edge.get(1);
                if (!visited[v]) {
                    pq.offer(new int[]{v, weight});
                }
            }
        }

        return total;
    }
}