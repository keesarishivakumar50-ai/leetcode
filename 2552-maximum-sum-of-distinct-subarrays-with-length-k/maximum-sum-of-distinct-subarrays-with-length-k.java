class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Set<Integer> hash = new HashSet<>();
        long sum = 0, max = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            while (hash.contains(nums[right])) {
                hash.remove(nums[left]);
                sum -= nums[left];
                left++;
            }

            sum += nums[right];
            hash.add(nums[right]);

            if (right - left + 1 == k) {
                max = Math.max(max, sum);
                hash.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
        }
        return max;
    }
}