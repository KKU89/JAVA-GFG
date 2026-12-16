class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int odd = 0;
        int start = -1;

        for (int i = 0; i < n; i++) {
            int deg = adj.get(i).size();
            if (deg > 0 && start == -1) {
                start = i;
            }
            if (deg % 2 != 0) {
                odd++;
            }
        }

        if (start == -1) {
            return 2;
        }

        if (odd != 0 && odd != 2) {
            return 0;
        }

        boolean[] visited = new boolean[n];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(start);
        visited[start] = true;

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    q.add(v);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }

        return odd == 0 ? 2 : 1;
    }
}