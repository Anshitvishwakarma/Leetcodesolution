class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min = Integer.MAX_VALUE;

for(int i = 0; i < nums.size(); i++){
    for(int j = i; j < nums.size(); j++){

        int len = j - i + 1;

        if(len >= l && len <= r){
            int s = 0;

            for(int k = i; k <= j; k++){
                s += nums.get(k);
            }

            if(s > 0){
                min = Math.min(min, s);
            }
        }
    }
}

return min == Integer.MAX_VALUE ? -1 : min;
    }
}