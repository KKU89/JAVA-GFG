class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);
        int n = times.length;
        long total = 0;
        while (n > 3) {
            long option1 = (long) times[0] + 2L * times[1] + times[n - 1];
            long option2 = 2L * times[0] + times[n - 2] + times[n - 1];
            total += Math.min(option1, option2);
            n -= 2;
        }
        if (n == 3) {
            total += (long) times[0] + times[1] + times[2];
        } else if (n == 2) {
            total += times[1];
        } else if (n == 1) {
            total += times[0];
        }
        return (int) total;
    }
}