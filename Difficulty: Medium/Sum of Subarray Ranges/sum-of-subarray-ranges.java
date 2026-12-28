class Solution {
    public int subarrayRanges(int[] arr) {
        return (int)(sumMax(arr) - sumMin(arr));
    }

    private long sumMax(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top >= 0 && arr[stack[top]] <= arr[i]) top--;
            left[i] = (top >= 0) ? i - stack[top] : i + 1;
            stack[++top] = i;
        }

        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && arr[stack[top]] < arr[i]) top--;
            right[i] = (top >= 0) ? stack[top] - i : n - i;
            stack[++top] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) arr[i] * left[i] * right[i];
        }
        return sum;
    }

    private long sumMin(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top >= 0 && arr[stack[top]] >= arr[i]) top--;
            left[i] = (top >= 0) ? i - stack[top] : i + 1;
            stack[++top] = i;
        }

        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && arr[stack[top]] > arr[i]) top--;
            right[i] = (top >= 0) ? stack[top] - i : n - i;
            stack[++top] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) arr[i] * left[i] * right[i];
        }
        return sum;
    }
}