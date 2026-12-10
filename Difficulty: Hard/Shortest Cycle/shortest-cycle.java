import java.util.*;

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;
        int[] dist = new int[n];
        int[] parent = new int[n];
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int s = 0; s < n && ans != 3; s++) {
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);
            dist[s] = 0;
            q.clear();
            q.add(s);

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        q.add(v);
                    } else if (parent[u] != v) {
                        ans = Math.min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}