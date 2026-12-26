class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int m = n + 2;
        // setup
        int[] a = new int[m];
        a[0] = 1;
        a[m - 1] = 1;
        for (int i = 0; i < n; i++) {
            a[i + 1] = nums[i];
        }

        int[][] dp = new int[m][m];

        for (int len = 2; len < m; len++) {
            for (int l = 0; l + len < m; l++) {
                int r = l + len;

                for (int k = l + 1; k < r; k++) {
                    int coins = dp[l][k] + a[l] * a[k] * a[r] + dp[k][r];
                    dp[l][r] = Math.max(dp[l][r], coins);
                }
            }
        }

        return dp[0][m - 1];
    }
}
