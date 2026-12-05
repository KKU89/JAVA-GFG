class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        int[] order = new int[n];
        int idx = 0;
        int[] it = new int[n];

        for (int s = 0; s < n; s++) {
            if (visited[s]) continue;
            java.util.ArrayDeque<Integer> stack = new java.util.ArrayDeque<>();
            stack.push(s);
            visited[s] = true;
            while (!stack.isEmpty()) {
                int u = stack.peek();
                ArrayList<Integer> nbrs = adj.get(u);
                if (it[u] < nbrs.size()) {
                    int v = nbrs.get(it[u]++);
                    if (!visited[v]) {
                        visited[v] = true;
                        stack.push(v);
                    }
                } else {
                    order[idx++] = u;
                    stack.pop();
                }
            }
        }

        ArrayList<ArrayList<Integer>> radj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) radj.add(new ArrayList<>());
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                radj.get(v).add(u);
            }
        }

        java.util.Arrays.fill(visited, false);
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            int s = order[i];
            if (visited[s]) continue;
            count++;
            java.util.ArrayDeque<Integer> stack = new java.util.ArrayDeque<>();
            stack.push(s);
            visited[s] = true;
            while (!stack.isEmpty()) {
                int u = stack.pop();
                for (int v : radj.get(u)) {
                    if (!visited[v]) {
                        visited[v] = true;
                        stack.push(v);
                    }
                }
            }
        }
        return count;
    }
}  