class Solution {

    public int mP(int i,int j,int prices[],int dp[][]){
        if(i >= prices.length){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }

        dp[i][j] = 0;

        if(j == 1){
            dp[i][j] = Math.max((-prices[i] + mP(i+1,0,prices,dp)),mP(i+1,1,prices,dp));
        }else{
            dp[i][j] = Math.max((prices[i] + mP(i+2,1,prices,dp)),mP(i+1,0,prices,dp));
        }
        return dp[i][j];
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int m = 2;

        int dp[][] = new int[n][m];
        for(int i=0 ; i<n ;i++){
            Arrays.fill(dp[i],-1);
        }

        return mP(0,1,prices,dp);
    }
}