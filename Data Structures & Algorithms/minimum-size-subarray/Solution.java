class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int left = 0; 
        int right;
        int sumOfWindow = 0;
        if (nums[left] >= target) return 1;
        for ( right = 0; right < nums.length; right++){

            sumOfWindow = sumOfWindow + nums[right];
            while (sumOfWindow >= target) {
                min = Math.min(right - left + 1, min);
                sumOfWindow = sumOfWindow - nums[left];
                left++;

            }
            
        }
        return min == Integer.MAX_VALUE ? 0 : min;

    }
}
