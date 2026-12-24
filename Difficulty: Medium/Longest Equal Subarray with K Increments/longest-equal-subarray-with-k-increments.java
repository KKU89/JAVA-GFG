class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int ans = 0;
        long sum = 0;
        java.util.Deque<Integer> dq = new java.util.ArrayDeque<>();

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) {
                dq.pollLast();
            }
            dq.offerLast(right);

            while (left <= right && (long)(right - left + 1) * arr[dq.peekFirst()] - sum > k) {
                sum -= arr[left];
                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }
                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}