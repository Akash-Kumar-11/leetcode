class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        if (ans == n) {
            return n;
        }

        ans++;

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 1; i < n - 1; i++) {
            long totalDiff = (long) nums[i + 1] - nums[i - 1];
            if (totalDiff % 2 != 0) {
                continue;
            }

            long step = totalDiff / 2;
            int currentLen = 3;

            if (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == step) {
                currentLen += left[i - 1] - 1;
            }
            if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == step) {
                currentLen += right[i + 1] - 1;
            }

            ans = Math.max(ans, currentLen);
        }

        return ans;
    }
}
