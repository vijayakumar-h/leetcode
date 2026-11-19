class Solution {
  int minSubArrayLen(int target, List<int> nums) {
    int left = 0;
    int minLength = nums.length + 1;
    int currentSum = 0;

    for (int right = 0; right < nums.length; right++) {
      currentSum += nums[right];

      while (currentSum >= target) {
        if ((right - left + 1) < minLength) {
          minLength = right - left + 1;
        }
        currentSum -= nums[left];
        left++;
      }
    }

    return minLength == nums.length + 1 ? 0 : minLength;
  }
}