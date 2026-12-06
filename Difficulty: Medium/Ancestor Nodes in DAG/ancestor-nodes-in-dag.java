class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indegree = new int[n];
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                indegree[v]++;
            }
        }

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int[] topo = new int[n];
        int index = 0;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            topo[index++] = u;
            for (int v : adj.get(u)) {
                if (--indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }

        BitSet[] ancestors = new BitSet[n];
        for (int i = 0; i < n; i++) {
            ancestors[i] = new BitSet(n);
        }

        for (int i = 0; i < n; i++) {
            int u = topo[i];
            for (int v : adj.get(u)) {
                ancestors[v].or(ancestors[u]);
                ancestors[v].set(u);
            }
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> list = new ArrayList<>();
            for (int j = ancestors[i].nextSetBit(0); j >= 0; j = ancestors[i].nextSetBit(j + 1)) {
                list.add(j);
            }
            result.add(list);
        }

        return result;
    }
}