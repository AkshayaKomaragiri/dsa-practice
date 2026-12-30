class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length -1;
        int current = 0;
        int[] arr = new int[2];
        while (right > left) {
            current = numbers[left] + numbers[right];
            if (current == target){
                arr[0] = left+1;
                arr[1] = right +1;
                return arr;
            }
            if (current > target){
                right--;
            }
            else if (current < target){
                left++;
            }
        }

        return arr;
        
    }
}
