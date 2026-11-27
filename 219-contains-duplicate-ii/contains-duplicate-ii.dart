class Solution {
  bool containsNearbyDuplicate(List<int> nums, int k) {
    final Set<int> result = {};
    for(int i=0; i<nums.length; i++){
        if(result.contains(nums[i])){
            return true;
        }
        result.add(nums[i]);
        if(result.length > k){
            result.remove(nums[i - k]);
        }
    }
    return false;
  }
}