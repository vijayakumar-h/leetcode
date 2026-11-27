class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> result = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            if(result.contains(nums[i])){
                return true;
            }
            result.add(nums[i]);
            if(result.size() > k){
                result.remove(nums[i - k]);
            }
        }
        return false;
    }
}