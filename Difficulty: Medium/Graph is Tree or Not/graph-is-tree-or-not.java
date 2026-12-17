class Solution {
    public boolean isTree(int V, int[][] edges) {
        int[] parent = new int[V];
        int[] size = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (u == v) {
                return false;
            }

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            if (rootU == rootV) {
                return false;
            }

            if (size[rootU] < size[rootV]) {
                int temp = rootU;
                rootU = rootV;
                rootV = temp;
            }

            parent[rootV] = rootU;
            size[rootU] += size[rootV];
        }

        int root = find(parent, 0);
        for (int i = 1; i < V; i++) {
            if (find(parent, i) != root) {
                return false;
            }
        }

        return true;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}