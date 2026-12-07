
class Solution {
    public int longestWPI(int[] hours) {

        int n = hours.length;
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (hours[i] > 8 ? 1 : -1);
        }

        int[] stack = new int[n + 1];
        int top = -1;

        // Build decreasing monotonic stack
        for (int i = 0; i <= n; i++) {
            if (top == -1 || prefix[i] < prefix[stack[top]]) {
                stack[++top] = i;
            }
        }

        int ans = 0;

        // Traverse from right to left
        for (int i = n; i >= 0; i--) {

            while (top >= 0 && prefix[i] > prefix[stack[top]]) {
                ans = Math.max(ans, i - stack[top]);
                top--;
            }
        }

        return ans;
    }
}
