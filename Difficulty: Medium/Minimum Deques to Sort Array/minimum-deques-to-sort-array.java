import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Integer.compare(arr[a], arr[b]));

        int[] pos = new int[n];
        for (int r = 0; r < n; r++) pos[r] = idx[r];

        int deques = 1;
        boolean hasAsc = false;

        for (int i = 1; i < n; i++) {
            if (pos[i] > pos[i - 1]) {
                hasAsc = true;
            } else if (hasAsc) {
                deques++;
                hasAsc = false;
            }
        }

        return deques;
    }
}