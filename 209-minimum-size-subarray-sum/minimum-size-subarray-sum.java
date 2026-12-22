class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int min = nums.length + 1;
       int left = 0 , right = 0;
       int sum = 0;
       while(right < nums.length){
        if(sum >= target){
            min = Math.min(min , right - left);
            sum = sum - nums[left];
            left++;
        }
        else{
            sum += nums[right];
            right++;
        }
       }
       while(sum >= target){
        min = Math.min(min , right - left);
        sum = sum - nums[left++];
       }
       if(min == nums.length + 1){
        return 0;
       }
       return min;
    }
}