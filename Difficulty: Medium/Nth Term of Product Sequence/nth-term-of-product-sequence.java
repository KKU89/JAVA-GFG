class Solution {
    static final int MOD = 1000000007;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) return arr[n];

        int[] f = new int[n + 1];
        long prod = 1;

        for (int i = 0; i < k; i++) {
            f[i] = arr[i];
            prod = prod * arr[i] % MOD;
        }

        for (int i = k; i <= n; i++) {
            f[i] = (int) prod;
            if (i == n) return f[i];

            prod = prod * f[i] % MOD;
            prod = prod * modInverse(f[i - k]) % MOD;
        }

        return f[n];
    }

    private long modInverse(long a) {
        return modPow(a, MOD - 2);
    }

    private long modPow(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}