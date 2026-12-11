
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Step 1: Find earliest matching positions
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                prefix[i] = j;
                j++;
            } else {
                prefix[i] = m;
            }
        }

        // Step 2: Find latest matching positions
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        // Step 3: Check if already a subsequence
        if (prefix[n - 1] < m) {
            return true;
        }

        // Step 4: Try replacing each character
        for (int i = 0; i < n; i++) {

            int left = (i == 0) ? -1 : prefix[i - 1];

            int right = (i == n - 1) ? m : suffix[i + 1];

            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}
