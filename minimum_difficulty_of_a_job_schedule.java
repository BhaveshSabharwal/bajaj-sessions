public int minimumDifficulty(int[] jobDifficulty, int d) {
    int n = jobDifficulty.length;
    int[][] dp = new int[d + 1][n + 1];

    for (int i = 0; i <= d; i++) {
        for (int j = 0; j <= n; j++) {
            dp[i][j] = Integer.MAX_VALUE;
        }
    }

    dp[0][0] = 0;

    for (int day = 1; day <= d; day++) {
        for (int i = day; i <= n; i++) {
            int maxDiff = 0;
            for (int j = i; j >= day; j--) {
                maxDiff = Math.max(maxDiff, jobDifficulty[j - 1]);
                if (dp[day - 1][j - 1] != Integer.MAX_VALUE) {
                    dp[day][i] = Math.min(dp[day][i], dp[day - 1][j - 1] + maxDiff);
                }
            }
        }
    }

    return dp[d][n];
}
