class Solution {
    public int mP(int i,int j,int step,int prices[],int dp[][][]){
        if(i == prices.length || step >= 2){
            return 0;
        }

        if(dp[i][j][step] != -1){
            return dp[i][j][step];
        }

        dp[i][j][step] = 0;

        if(j == 1){
            int buy = -prices[i] + mP(i+1,0,step,prices,dp);
            int not_buy = 0+ mP(i+1,1,step,prices,dp);

            dp[i][j][step] = Math.max(buy,not_buy);
        }else{
            int sell = prices[i] +  mP(i+1,1,step+1,prices,dp);
            int not_sell = 0+ mP(i+1,0,step,prices,dp);

            dp[i][j][step] = Math.max(sell,not_sell);
        }
        return dp[i][j][step];
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int m = 2;

        int dp[][][] = new int[n][m][m];

        for(int i = 0 ; i<n; i++){
            for(int j=0 ; j<2 ; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }

        return mP(0,1,0,prices,dp);
    }
}