class Solution {
    public int missingNumber(int[] nums) {
        
        int n=nums.length;
      int s=n*(n+1)/2;
      int ans=0;
      for(int k :nums){
        ans+=k;

      }

            return s-ans;
             
    }
}