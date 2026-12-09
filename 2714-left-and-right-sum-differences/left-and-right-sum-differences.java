
class Solution {
    public int[] leftRightDifference(int[] nums) {
        int sum = 0;
        int right = 0;
        int n = nums.length;

        int[] ans = new int[n];
        int left = 0;

       
        for (int k : nums) {
            sum += k;
        }
        for (int i = 0; i < n; i++) {
            right = sum - left - nums[i];

            ans[i] = Math.abs(left - right);

            left += nums[i];
        }

        return ans;
    }
}
