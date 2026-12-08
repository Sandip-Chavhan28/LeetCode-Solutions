class Solution {

    public int FTS(int i,int target,int nums[],int dp[][]){
        if(i == nums.length && target == 0){
            return 1;
        }
        if(i>= nums.length){
            return 0;
        }

        if(dp[i][target] != -1){
            return dp[i][target];
        }

        if(nums[i] <= target){
            int take = FTS(i+1,target-nums[i],nums,dp);
            int non_take = FTS(i+1,target,nums,dp);

            dp[i][target] = take + non_take;
        }else{
            dp[i][target] = FTS(i+1,target,nums,dp);
        }
        return dp[i][target];
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int sum = 0 ;

        for(int x : nums){
            sum +=x;
        }
        int required = (sum + target)/2;

        if(Math.abs(target) > sum || (sum + target) % 2 != 0){
            return 0;
        }
    
        int dp[][] = new int[n+1][required+1];


        for(int i=0 ; i<n+1 ; i++){
            Arrays.fill(dp[i],-1);
        }

        return FTS(0,required,nums,dp);

    }
}