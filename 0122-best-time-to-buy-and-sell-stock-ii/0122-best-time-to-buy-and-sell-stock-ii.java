class Solution {

    public int mP(int i,int j,int prices[],int dp[][]){
        if(i == prices.length){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        dp[i][j] = 0;

        if(j == 1){
            int take = -prices[i] + mP(i+1,0,prices,dp);
            int non_take = 0 + mP(i+1,1,prices,dp);

            dp[i][j] = Math.max(take,non_take);
        }else{
            int take = prices[i] + mP(i+1,1,prices,dp);
            int non_take =0 + mP(i+1,0,prices,dp) ;

            dp[i][j] = Math.max(take,non_take);
        }
        return dp[i][j];
    }
    public int maxProfit(int[] prices) {
        // int profit = 0;

        // for(int i = 1; i < prices.length; i++) {
        //     if(prices[i] > prices[i - 1]) {
        //         profit += prices[i] - prices[i - 1];
        //     }
        // }

        // return profit;


        int n = prices.length;
        int m = 2;

        int dp[][]= new int[n][m];

        for(int i=0 ; i<n ;i++){
            Arrays.fill(dp[i],-1);
        }


        return mP(0,1,prices,dp);
    }

}