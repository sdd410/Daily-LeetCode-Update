package graphs;

/**
 * 200. Number of Islands
 */
public class NumberOfIslands {

    private void dfs(int i, int j, boolean[][] visited, char[][] grid, int n, int m) {
        if (i < 0 || j < 0 || i >= n || j >= m || visited[i][j] || grid[i][j] != '1') {
            return;
        }

        visited[i][j] = true;

        dfs(i, j - 1, visited, grid, n, m);
        dfs(i + 1, j, visited, grid, n, m);
        dfs(i, j + 1, visited, grid, n, m);
        dfs(i - 1, j, visited, grid, n, m);
    }

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];
        int component = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    dfs(i, j, visited, grid, n, m);
                    component++;
                }
            }
        }

        return component;
    }
}
