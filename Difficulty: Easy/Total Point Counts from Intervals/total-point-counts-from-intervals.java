class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];
        for (int[] interval : intervals) {
            int l = interval[0], r = interval[1], count = interval[2];
            diff[l] += count;
            if (r + 1 < n) diff[r + 1] -= count;
        }
        int[] result = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            result[i] = running;
        }
        return result;
    }
}