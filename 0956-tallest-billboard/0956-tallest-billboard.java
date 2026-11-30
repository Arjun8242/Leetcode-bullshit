class Solution {
    int[][] dp;

    public int tallestBillboard(int[] rods) {
        int n = rods.length;

        dp = new int[21][10002];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(n - 1, 0, rods)/2;
    }

    public int solve(int ind, int diff, int[] rods) {

        if (ind < 0) {
            if (diff==0) {
                return 0;
            }
            return Integer.MIN_VALUE;
        }

        if (dp[ind][diff+5000] != -1) {
            return dp[ind][diff+5000];
        }

        int skip = solve(ind - 1, diff, rods);

        int left = rods[ind]+solve(ind - 1, diff+rods[ind], rods);

        int right = rods[ind]+solve(ind - 1, diff-rods[ind], rods);

        return dp[ind][diff+5000] = Math.max(skip, Math.max(left, right));
    }
}