class Solution {

    // public int LIS(int nums[],int temp[],int i,int j,int dp[][]){
    //     if(i == nums.length || j == temp.length){
    //         return 0;
    //     }
    //     if(dp[i][j] != -1){
    //         return dp[i][j];
    //     }

    //     if(nums[i] == temp[j]){
    //         dp[i][j] =  1+LIS(nums,temp,i+1,j+1,dp);
    //     }else{
    //         int reduceone = LIS(nums,temp,i+1,j,dp);
    //         int reducesec = LIS(nums,temp,i,j+1,dp);

    //         dp[i][j] =  Math.max(reduceone,reducesec);
    //     }
    //     return dp[i][j];
    // }

    public int mid(ArrayList<Integer>list,int target){
        int low = 0 ;
        int high = list.size()-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(list.get(mid) == target){
                return mid;
            }else if(list.get(mid) > target){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        // HashSet<Integer>set = new HashSet<>();
        // for(int i=0 ; i<nums.length; i++){
        //     set.add(nums[i]);
        // }

        // int temp[] = new int[set.size()];
        // int index = 0;
        // for(int val : set){
        //     temp[index++] = val;
        // }
        // int dp[][] = new int[n+1][set.size()+1];
        // for(int i=0 ; i<n+1 ; i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // Arrays.sort(temp);
        // return LIS(nums,temp,0,0,dp);

        ArrayList<Integer> list = new ArrayList<>();
        list.add(nums[0]);

        for(int i=1 ; i<nums.length; i++){

            if(list.get(list.size()-1) < nums[i]){
                list.add(nums[i]);
            }else{
                int index = mid(list,nums[i]);
                list.set(index,nums[i]);
            }
        }
        return list.size();


    }
}