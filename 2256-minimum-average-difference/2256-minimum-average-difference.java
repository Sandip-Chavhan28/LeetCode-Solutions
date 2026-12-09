class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Integer.MAX_VALUE;
        int minIdx = -1;
        int n = nums.length;
        long leftsum[] = new long[n];
        long rightsum[] = new long[n];
        leftsum[0] = nums[0];
        for(int i=1 ; i<n ; i++){
            leftsum[i] = leftsum[i-1]+nums[i];
        }

        rightsum[n-1] = nums[n-1];
        for(int i=n-2 ; i>=0 ; i--){
            rightsum[i] = rightsum[i+1]+nums[i];
        }

        for(int i=0 ; i<n-1 ;i++){
            long lav = leftsum[i] / (i+1);
            long rav = rightsum[i+1] / (n-i-1);
            long absolute = Math.abs(lav-rav);
            if(absolute < min){
                min = Math.min(min,absolute);
                minIdx = i;
            }
        }

        // whole average is not compared so that we compare it
        if(Math.abs(leftsum[n-1]/n)  < min){
            minIdx = n-1;
        }
        return minIdx;
    }
}