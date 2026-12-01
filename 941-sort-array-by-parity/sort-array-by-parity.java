class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int i=0;
        int j=0;
        
        while(i<nums.length){
            if(nums[i]%2!=1){
                int t=nums[i];
                nums[i]=nums[j];
                nums[j]=t;
                j++;
            }
            i++;
        }
return nums;      
    }
}