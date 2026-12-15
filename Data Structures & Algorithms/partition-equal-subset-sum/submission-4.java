class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;

        int target = 0;
        for (int num : nums) {
            target += num;
        }

        if (target % 2 == 1)
            return false;
        target /= 2;

        Boolean[][] memo = new Boolean[n][target + 1];

        return canMake(0, nums, target, memo);
    }

    public boolean canMake(int start, int[] nums, int target, Boolean[][] memo) {
        if (target == 0)
            return true;
        if (start >= nums.length)
            return false;

        if(memo[start][target] != null){
            return memo[start][target];
        }

        // include && exclude
        boolean possible = nums[start] <= target && canMake(start + 1, nums, target - nums[start], memo) || canMake(start + 1, nums, target, memo);

        memo[start][target] = possible;
        return possible;
    }
}
