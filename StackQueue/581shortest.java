
class Solution {
    public int findUnsortedSubarray(int[] nums) {

        int n = nums.length;
        Stack<Integer> st = new Stack<>();

        int start = n;
        int end = 0;

        // Increasing monotonic stack
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && nums[i] < nums[st.peek()]) {
                start = Math.min(start, st.pop());
            }

            st.push(i);
        }

        st.clear();

        // Decreasing monotonic stack
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && nums[i] > nums[st.peek()]) {
                end = Math.max(end, st.pop());
            }

            st.push(i);
        }

        return end > start ? end - start + 1 : 0;
    }
}
