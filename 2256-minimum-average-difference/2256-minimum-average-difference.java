class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n == 0 || n == 1){
            return 0;
        }
        long rightSum = 0;
        for(int num : nums){
            rightSum = rightSum + num;
        }
        long min = Long.MAX_VALUE;
        int ans = 0;
        long prevSum = 0;
        for(int i=0;i<nums.length;i++){
            prevSum = prevSum + nums[i];
            rightSum = rightSum - nums[i];
            long leftAvg = prevSum/(i+1);
            long rightAvg = (i == n-1) ? 0 : rightSum/(n-i-1);
            long diff = Math.abs(leftAvg-rightAvg);
            
            if(diff < min){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}