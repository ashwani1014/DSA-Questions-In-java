
class Solution {

    int[][] rects;
    int[] prefix;
    Random random = new Random();
    int total = 0;

    public Solution(int[][] rects) {
        this.rects = rects;
        prefix = new int[rects.length];

        for (int i = 0; i < rects.length; i++) {
            int[] r = rects[i];

            int points = (r[2] - r[0] + 1) *
                         (r[3] - r[1] + 1);

            total += points;
            prefix[i] = total;
        }
    }

    public int[] pick() {

        int target = random.nextInt(total) + 1;

        int left = 0;
        int right = prefix.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefix[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int[] r = rects[left];

        int width = r[2] - r[0] + 1;

        int offset = target - (left == 0 ? 0 : prefix[left - 1]);

        int x = r[0] + (offset - 1) % width;
        int y = r[1] + (offset - 1) / width;

        return new int[]{x, y};
    }
}
