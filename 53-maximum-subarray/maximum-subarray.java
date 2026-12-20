class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum= nums[0];
        int maxcurrentsum=nums[0];
        for(int i= 1; i<nums.length;i++){
             maxcurrentsum=Math.max(nums[i],maxcurrentsum+nums[i]);
             maxsum=Math.max(maxsum,maxcurrentsum);
        }
        return maxsum;
    }
}