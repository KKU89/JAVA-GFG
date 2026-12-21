class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        int[] dp = new int[m + 1];
        int best = 0;
        for (int i = 1; i <= n; i++) {
            int prev = 0;
            for (int j = 1; j <= m; j++) {
                int temp = dp[j];
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev + 1;
                    if (dp[j] > best) best = dp[j];
                } else {
                    dp[j] = 0;
                }
                prev = temp;
            }
        }
        return best;
    }
}