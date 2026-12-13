import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] state = new int[n];
        int[] depth = new int[n];
        int ans = -1;

        for (int s = 0; s < n; s++) {
            if (state[s] != 0) continue;

            int u = s;
            int d = 0;

            while (u != -1 && state[u] == 0) {
                state[u] = 1;
                depth[u] = d++;
                if (adj.get(u).isEmpty()) {
                    u = -1;
                } else {
                    u = adj.get(u).get(0);
                }
            }

            if (u != -1 && state[u] == 1) {
                ans = Math.max(ans, d - depth[u]);
            }

            u = s;
            while (u != -1 && state[u] == 1) {
                state[u] = 2;
                if (adj.get(u).isEmpty()) {
                    u = -1;
                } else {
                    u = adj.get(u).get(0);
                }
            }
        }

        return ans;
    }
}