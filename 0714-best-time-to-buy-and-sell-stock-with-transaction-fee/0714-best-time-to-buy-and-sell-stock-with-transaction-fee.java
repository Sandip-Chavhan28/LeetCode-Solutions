class Solution {
    public int mP(int i,int j,int prices[],int fee,int dp[][]){
        if(i == prices.length){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }

        if(j == 1){
            dp[i][j] = Math.max(-prices[i]+mP(i+1,0,prices,fee,dp),mP(i+1,1,prices,fee,dp));
        }else{
            dp[i][j] = Math.max(prices[i]-fee+mP(i+1,1,prices,fee,dp),mP(i+1,0,prices,fee,dp));
        }

        return dp[i][j];
    }

    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;

        int dp[][] = new int[n][2];
        for(int i=0 ; i<n; i++){
            Arrays.fill(dp[i],-1);
        }
        return mP(0,1,prices,fee,dp);
    }
}