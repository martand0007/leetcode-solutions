
class Solution {

    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int rootX = find(r[0]);
                int rootY = find(r[1]);

                // Check whether merging u and v violates a restriction
                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[rootU] = rootV;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    // Find with path compression
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}
