class Solution {
    public int maxProduct(int[] nums) {
        int max =nums[0];
        int min=nums[0];
        int ans=nums[0];
        for(int i=1;i<nums.length;i++){
         //   ans+=nums[i];
            if(nums[i]<0){
                int t=max;
                max=min;
                min=t;
            }
            min=Math.min(nums[i],min*nums[i]);
            max=Math.max(nums[i],max*nums[i]);
            ans=Math.max(ans,max);

        }
        return ans;
        
    }
}