import java.util.*;

public class CaptureLogic {

    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};

    public static void capture(Board board) {
        char[][] grid = board.getGrid();
        int n = board.getSize();
        boolean[][] visited = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == '.' && !visited[i][j]) {
                    List<int[]> region = new ArrayList<>();
                    Set<Character> boundary = new HashSet<>();

                    dfs(i, j, grid, visited, region, boundary, n);

                    if (boundary.size() == 1 && !touchesBoundary(region, n)) {
                        char owner = boundary.iterator().next();
                        for (int[] cell : region)
                            grid[cell[0]][cell[1]] = owner;
                    }
                }
            }
        }
    }

    private static void dfs(int x, int y, char[][] grid, boolean[][] visited,
                            List<int[]> region, Set<Character> boundary, int n) {

        visited[x][y] = true;
        region.add(new int[]{x, y});

        for (int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];

            if (nx < 0 || ny < 0 || nx >= n || ny >= n)
                continue;

            if (grid[nx][ny] == '.') {
                if (!visited[nx][ny])
                    dfs(nx, ny, grid, visited, region, boundary, n);
            } else {
                boundary.add(grid[nx][ny]);
            }
        }
    }

    private static boolean touchesBoundary(List<int[]> region, int n) {
        for (int[] cell : region) {
            int x = cell[0];
            int y = cell[1];
            if (x == 0 || y == 0 || x == n - 1 || y == n - 1)
                return true;
        }
        return false;
    }
}