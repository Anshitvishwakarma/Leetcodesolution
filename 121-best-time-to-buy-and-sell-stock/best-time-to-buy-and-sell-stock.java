class Solution {
    public int maxProfit(int[] nums) {
        int min=Integer.MAX_VALUE;
        int pro=0;
    
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            min=Math.min(min,nums[i]);
            pro=nums[i]-min;
            max=Math.max(max,pro);
        }
        return max;
    }
}