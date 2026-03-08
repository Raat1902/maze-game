import java.util.ArrayDeque;

public class Solver {
    public void solve(Maze maze) {
        maze.clearPathDots();

        char[][] grid = maze.grid();
        int height = maze.height();
        int width = maze.width();

        int sy = 1, sx = 1;
        int ey = height - 2, ex = width - 2;

        boolean[][] visited = new boolean[height][width];
        int[][] parentY = new int[height][width];
        int[][] parentX = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                parentY[y][x] = -1;
                parentX[y][x] = -1;
            }
        }

        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{sy, sx});
        visited[sy][sx] = true;

        int[] dy = {-1, 1, 0, 0};
        int[] dx = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] cur = q.removeFirst();
            int y = cur[0];
            int x = cur[1];

            if (y == ey && x == ex) break;

            for (int i = 0; i < 4; i++) {
                int ny = y + dy[i];
                int nx = x + dx[i];

                if (ny < 0 || ny >= height || nx < 0 || nx >= width) continue;
                if (visited[ny][nx]) continue;
                if (grid[ny][nx] == '#') continue;

                visited[ny][nx] = true;
                parentY[ny][nx] = y;
                parentX[ny][nx] = x;
                q.addLast(new int[]{ny, nx});
            }
        }

        if (!visited[ey][ex]) {
            return;
        }

        int cy = ey;
        int cx = ex;

        while (!(cy == sy && cx == sx)) {
            int py = parentY[cy][cx];
            int px = parentX[cy][cx];

            if (py == -1 || px == -1) break;

            if (!(cy == ey && cx == ex) && !(cy == sy && cx == sx) && grid[cy][cx] == ' ') {
                grid[cy][cx] = '.';
            }

            cy = py;
            cx = px;
        }

        grid[sy][sx] = 'S';
        grid[ey][ex] = 'E';
    }
}
