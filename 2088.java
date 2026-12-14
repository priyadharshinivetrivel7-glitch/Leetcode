class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return count(grid, 1) + count(grid, -1);
    }

    private int count(int[][] grid, int dir) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        int start = dir == 1 ? m - 1 : 0;
        int end = dir == 1 ? -1 : m;
        int step = dir == 1 ? -1 : 1;

        for (int i = start; i != end; i += step) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    int next = i + dir;

                    if (next >= 0 && next < m &&
                        j > 0 && j < n - 1) {

                        dp[i][j] += Math.min(
                            dp[next][j - 1],
                            Math.min(dp[next][j], dp[next][j + 1])
                        );
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
