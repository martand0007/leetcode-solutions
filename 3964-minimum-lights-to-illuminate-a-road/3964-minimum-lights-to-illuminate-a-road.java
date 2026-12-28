
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy traversal
        int active = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Position is not illuminated
            if (active == 0) {
                ans++;

                // Install a bulb to cover i, i+1, i+2
                active++;

                // Remove its coverage after i+2
                int end = Math.min(n, i + 3);
                diff[end]--;
            }
        }

        return ans;
    }
}
