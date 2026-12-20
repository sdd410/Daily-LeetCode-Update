package graphs;

/**
 * 695. Max Area of Island
 */
public class MaxAreaOfIsland {

    private int dfs(int i, int j, boolean[][] vis, int[][] grid, int n, int m) {
        if (i < 0 || j < 0 || i >= n || j >= m || vis[i][j] || grid[i][j] != 1) {
            return 0;
        }

        vis[i][j] = true;
        return 1 + dfs(i + 1, j, vis, grid, n, m) + dfs(i, j + 1, vis, grid, n, m)
                + dfs(i - 1, j, vis, grid, n, m) + dfs(i, j - 1, vis, grid, n, m);
    }

    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        int size = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    size = Math.max(size, dfs(i, j, vis, grid, n, m));
                }
            }
        }

        return size;
    }
}
