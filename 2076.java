class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int k = 0; k < requests.length; k++) {
            int u = requests[k][0];
            int v = requests[k][1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            boolean valid = true;

            for (int[] r : restrictions) {
                int x = find(parent, r[0]);
                int y = find(parent, r[1]);

                if ((x == pu && y == pv) || (x == pv && y == pu)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                ans[k] = true;
            } else {
                ans[k] = false;
            }
        }

        return ans;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}
