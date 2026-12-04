class Solution {

    public int CC(int i,int amount,int coins[],int dp[][]){
        if(i >= coins.length){
            return 0;
        }
        if(amount == 0){
            return 1;
        }

        if(dp[i][amount] != -1){
            return dp[i][amount];
        }

        if(coins[i] <= amount){
            int take = CC(i,amount-coins[i],coins,dp);
            int non_take = CC(i+1,amount,coins,dp);
            dp[i][amount] = take + non_take;
        }else{
            dp[i][amount] = CC(i+1,amount,coins,dp);
        }
        return dp[i][amount];
    }
    public int change(int amount, int[] coins) {
        int dp[][] = new int[coins.length+1][amount+1];

        for(int i=0 ; i<coins.length ; i++){
            Arrays.fill(dp[i],-1);
        }

        return CC(0,amount,coins,dp);
    }
}