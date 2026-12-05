class Solution {
    int fun(int i, int j, int[] piles, Integer[][] dp) {
        if (i > j) {
            return 0;
        }
        if (dp[i][j] != null) {
            return dp[i][j];
        }
        int left = piles[i] - fun(i + 1, j, piles, dp);
        int right = piles[j] - fun(i, j - 1, piles, dp);
        return dp[i][j] = Math.max(left, right);
    }

    public boolean stoneGame(int[] piles) {
        int n = piles.length;

        Integer[][] dp = new Integer[n][n];

        return fun(0, n - 1, piles, dp) > 0;
    }
}