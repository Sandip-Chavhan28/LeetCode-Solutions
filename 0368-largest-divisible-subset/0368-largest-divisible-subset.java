class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        int maxi = 0;
        List<Integer> list = new ArrayList<>();
        
        Arrays.sort(nums);

        int dp[] = new int[n];
        int hash[] = new int[n];
        for(int i=0 ; i<n ;i++){
            dp[i] = 1;
            hash[i] = i;
        }
        int max = 1;

        for(int i=1 ; i<n ; i++){
            for(int j = 0 ; j<i ; j++){
                if(nums[i] % nums[j] == 0 && dp[i] < dp[j]+1){
                    dp[i] = dp[j] + 1;
                    hash[i] = j; 
                }
            }
            if(dp[i] > max){
                max = dp[i];
                maxi = i;
            }
        }
        list.add(nums[maxi]);
        while(hash[maxi] != maxi){
            maxi = hash[maxi];
            list.add(nums[maxi]);
        }

        Collections.reverse(list);
        return list;
    }
}