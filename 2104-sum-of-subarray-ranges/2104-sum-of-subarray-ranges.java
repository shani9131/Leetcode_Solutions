class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        return getSum(nums, n, true) - getSum(nums, n, false);
    }

    // Helper to calculate contribution of each element
    private long getSum(int[] nums, int n, boolean isMax) {
        long sum = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {
            int cur = i == n ? (isMax ? Integer.MAX_VALUE : Integer.MIN_VALUE) : nums[i];

            while (!stack.isEmpty() && 
                  (isMax ? nums[stack.peek()] <= cur : nums[stack.peek()] >= cur)) {
                int idx = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                long count = (long)(idx - left) * (right - idx);
                sum += (long) nums[idx] * count;
            }
            stack.push(i);
        }
        return sum;
    }
}