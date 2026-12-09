class Solution {
    public int maxSumMinProduct(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];

        // Prefix sum
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Stack<Integer> stack = new Stack<>();
        long max = 0;

        for (int i = 0; i <= n; i++) {

            long current = (i == n) ? 0 : nums[i];

            while (!stack.isEmpty() && nums[stack.peek()] > current) {
                int minIndex = stack.pop();

                int left = stack.isEmpty() ? 0 : stack.peek() + 1;
                int right = i - 1;

                long subarraySum = prefix[right + 1] - prefix[left];

                long product = subarraySum * nums[minIndex];

                max = Math.max(max, product);
            }

            stack.push(i);
        }

        return (int) (max % 1_000_000_007);
    }
}
