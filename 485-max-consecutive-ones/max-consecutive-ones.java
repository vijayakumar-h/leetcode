class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int currentCount = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(nums[i] == 1){
                currentCount ++;
            }else{
                if(maxCount < currentCount){
                    maxCount = currentCount;
                }
                currentCount = 0;
            }
        }
         if(maxCount < currentCount){
                    maxCount = currentCount;
                }
        return maxCount;
    }
}