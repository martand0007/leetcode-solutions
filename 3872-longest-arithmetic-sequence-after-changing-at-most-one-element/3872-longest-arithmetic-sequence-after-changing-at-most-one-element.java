class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            left[i] = (i > 1 && diff[i] == diff[i - 1])
                    ? left[i - 1] + 1 : 2;

            maxLen = Math.max(maxLen, left[i]);
        }

        for (int i = n - 1; i >= 1; i--) {
            right[i] = (i < n - 1 && diff[i] == diff[i + 1])
                    ? right[i + 1] + 1 : 2;
        }

        int ans = Math.min(n, maxLen + 1);

        for (int i = 1; i < n - 1; i++) {
            int d = nums[i + 1] - nums[i - 1];

            if (d % 2 != 0) continue;

            d /= 2;

            int l = 1, r = 1;

            if (i - 1 >= 1 && diff[i - 1] == d)
                l = left[i - 1];

            if (i + 2 < n && diff[i + 2] == d)
                r = right[i + 2];

            ans = Math.max(ans, l + 1 + r);
        }

        return ans;
    }
}