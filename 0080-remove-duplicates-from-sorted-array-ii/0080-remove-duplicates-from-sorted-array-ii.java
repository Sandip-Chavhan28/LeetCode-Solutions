class Solution {
    public int removeDuplicates(int[] nums) {
        int idx = 0;
        for(int i=0 ; i<nums.length; i++){
            int curr = nums[i];
            int count = 0;

            while(i < nums.length && nums[i] == curr){
                count++;
                i++;
            }
            i--;

            if(count < 2){
                nums[idx++] = curr;
            }else{
                nums[idx++] = curr;
                nums[idx++] = curr;
            }
        }
        return idx;
    }
}