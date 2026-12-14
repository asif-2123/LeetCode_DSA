class Solution {
    public int climbStairs(int n) {
        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);

        dp[0] = 1;
        for(int i = 1; i <= n; i++){
            int oneStep = dp[i-1];
            int twoStep = (i >= 2) ? dp[i-2] : 0;

            dp[i] = oneStep + twoStep;
        }
        return dp[n];
    }
}