
class Solution {
    public int totalStrength(int[] strength) {

        int n = strength.length;
        long MOD = 1_000_000_007L;

        int[] left = new int[n];
        int[] right = new int[n];

        // Previous strictly smaller element
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() &&
                   strength[st.peek()] >= strength[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next smaller or equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() &&
                   strength[st.peek()] > strength[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        // Prefix sum
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] =
                (prefix[i] + strength[i]) % MOD;
        }

        // Prefix sum of prefix sums
        long[] pp = new long[n + 2];

        for (int i = 0; i <= n; i++) {
            pp[i + 1] = (pp[i] + prefix[i]) % MOD;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {

            long l = i - left[i];
            long r = right[i] - i;

            long sumRight =
                (pp[right[i] + 1] - pp[i + 1] + MOD) % MOD;

            long sumLeft =
                (pp[i + 1] - pp[left[i] + 1] + MOD) % MOD;

            long total =
                (l * sumRight % MOD -
                 r * sumLeft % MOD + MOD) % MOD;

            long contribution =
                strength[i] * total % MOD;

            ans = (ans + contribution) % MOD;
        }

        return (int) ans;
    }
}
