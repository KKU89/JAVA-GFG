import java.util.*;

class Solution {
    int reachableRooms(int n, int gates[][]) {
        List<Integer>[] adj = new ArrayList[n + 1];
        List<Integer>[] rev = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }

        for (int[] gate : gates) {
            int u = gate[0];
            int v = gate[1];
            adj[u].add(v);
            rev[v].add(u);
        }

        boolean[] vis = new boolean[n + 1];
        int[] order = new int[n];
        int[] next = new int[n + 1];
        int idx = 0;

        for (int i = 1; i <= n; i++) {
            if (vis[i]) continue;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(i);

            while (!stack.isEmpty()) {
                int v = stack.peek();
                if (!vis[v]) vis[v] = true;

                boolean pushed = false;
                while (next[v] < adj[v].size()) {
                    int to = adj[v].get(next[v]++);
                    if (!vis[to]) {
                        stack.push(to);
                        pushed = true;
                        break;
                    }
                }

                if (!pushed) {
                    order[idx++] = stack.pop();
                }
            }
        }

        int[] comp = new int[n + 1];
        int[] compSize = new int[n + 1];
        int cid = 0;

        for (int i = n - 1; i >= 0; i--) {
            int s = order[i];
            if (comp[s] != 0) continue;

            cid++;
            int count = 0;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(s);
            comp[s] = cid;

            while (!stack.isEmpty()) {
                int v = stack.pop();
                count++;

                for (int to : rev[v]) {
                    if (comp[to] == 0) {
                        comp[to] = cid;
                        stack.push(to);
                    }
                }
            }

            compSize[cid] = count;
        }

        boolean[] hasOut = new boolean[cid + 1];

        for (int u = 1; u <= n; u++) {
            for (int v : adj[u]) {
                if (comp[u] != comp[v]) {
                    hasOut[comp[u]] = true;
                }
            }
        }

        int sinkCount = 0;
        int answer = 0;

        for (int c = 1; c <= cid; c++) {
            if (!hasOut[c]) {
                sinkCount++;
                answer = compSize[c];
            }
        }

        return sinkCount == 1 ? answer : 0;
    }
}