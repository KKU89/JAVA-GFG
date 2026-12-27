class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int m = r - l + 1;
        int incLen = Math.max(2, n - m + 1);
        if (incLen > m || incLen > n - 1) {
            return new int[]{-1};
        }

        int decLen = n - incLen + 1;
        int[] ans = new int[n];
        int idx = 0;

        int start = r - incLen + 1;
        for (int v = start; v <= r; v++) {
            ans[idx++] = v;
        }

        for (int v = r - 1; v >= r - decLen + 1; v--) {
            ans[idx++] = v;
        }

        return ans;
    }
}