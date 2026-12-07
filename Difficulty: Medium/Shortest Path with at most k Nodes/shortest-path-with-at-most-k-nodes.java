class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        int INF = 1_000_000_000;
        int[] dist = new int[V];
        java.util.Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] next = dist.clone();
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];
                if (dist[u] != INF) {
                    next[v] = Math.min(next[v], dist[u] + w);
                }
            }
            dist = next;
        }

        return dist[dst] >= INF ? -1 : dist[dst];
    }
}