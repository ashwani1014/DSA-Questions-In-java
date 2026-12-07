
class Solution {
    public int longestWPI(int[] hours) {

        int n = hours.length;
        int[] prefix = new int[n + 1];

        // Calculate prefix sum
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (hours[i] > 8 ? 1 : -1);
        }

        int maxLength = 0;

        // Find longest interval with positive sum
        for (int i = 0; i <= n; i++) {

            if (prefix[i] > 0) {
                maxLength = i;
            }
            else {
                int left = 0;
                int right = i - 1;

                while (left <= right) {
                    int mid = left + (right - left) / 2;

                    if (prefix[mid] < prefix[i]) {
                        maxLength = Math.max(maxLength, i - mid);
                        right = mid - 1;
                    }
                    else {
                        left = mid + 1;
                    }
                }
            }
        }

        return maxLength;
    }
}
