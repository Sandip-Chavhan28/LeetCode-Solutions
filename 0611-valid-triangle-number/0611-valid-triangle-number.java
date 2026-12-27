class Solution {
    public int triangleNumber(int[] nums) {
        int n = nums.length;
        int count = 0 ;
        Arrays.sort(nums);

        for(int i=0 ; i<n ; i++){
            for(int j= i+1 ; j<n ; j++){
                for(int k=j+1 ; k<n ; k++){
                    if(nums[i]+nums[j] > nums[k]){
                        count++;
                    }else{
                        break;
                    }
                }
            }
        }
        return count;
    }
}