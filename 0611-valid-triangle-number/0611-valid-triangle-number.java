class Solution {
    public int triangleNumber(int[] nums) {
        int n = nums.length;
        int count = 0 ;
        Arrays.sort(nums);
        for(int k=n-1 ; k>=2 ; k--){
            int i=0;
            int j = k-1;

            while(i<j){
                if(nums[i]+nums[j] > nums[k]){
                    count+= j-i;
                    j--;
                }else{
                    i++;
                }
            }
        }


        //Brute force with some optimization
        // for(int i=0 ; i<n ; i++){
        //     for(int j= i+1 ; j<n ; j++){
        //         for(int k=j+1 ; k<n ; k++){
        //             if(nums[i]+nums[j] > nums[k]){
        //                 count++;
        //             }else{
        //                 break;
        //             }
        //         }
        //     }
        // }
        return count;
    }
}