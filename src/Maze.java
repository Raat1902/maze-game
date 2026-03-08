
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Maze {
    private final int width;
    private final int height;
    private final char[][] grid;
    private final Random random = new Random();

    public Maze(int width, int height) {
        if (width < 5 || height < 5) {
            throw new IllegalArgumentException("Width/height must be at least 5.");
        }
        if (width % 2 == 0 || height % 2 == 0) {
            throw new IllegalArgumentException("Width/height must be odd for proper maze generation.");
        }
        this.width = width;
        this.height = height;
        this.grid = new char[height][width];
        fill('#');
    }

    public void generate() {
        fill('#');

        int startY = 1;
        int startX = 1;

        ArrayDeque<int[]> stack = new ArrayDeque<>();
        grid[startY][startX] = ' ';
        stack.push(new int[]{startY, startX});

        while (!stack.isEmpty()) {
            int[] cur = stack.peek();
            int cy = cur[0];
            int cx = cur[1];

            List<int[]> neighbors = new ArrayList<>();
            int[] dy = {-2, 2, 0, 0};
            int[] dx = {0, 0, -2, 2};

            for (int i = 0; i < 4; i++) {
                int ny = cy + dy[i];
                int nx = cx + dx[i];
                if (ny > 0 && ny < height - 1 && nx > 0 && nx < width - 1 && grid[ny][nx] == '#') {
                    neighbors.add(new int[]{ny, nx});
                }
            }

            if (!neighbors.isEmpty()) {
                int[] next = neighbors.get(random.nextInt(neighbors.size()));
                int ny = next[0];
                int nx = next[1];

                grid[(cy + ny) / 2][(cx + nx) / 2] = ' ';
                grid[ny][nx] = ' ';
                stack.push(new int[]{ny, nx});
            } else {
                stack.pop();
            }
        }

        grid[1][1] = 'S';
        grid[height - 2][width - 2] = 'E';
    }

    public void clearPathDots() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x] == '.') grid[y][x] = ' ';
            }
        }
        grid[1][1] = 'S';
        grid[height - 2][width - 2] = 'E';
    }

    public void display() {
        for (int y = 0; y < height; y++) {
            System.out.println(new String(grid[y]));
        }
    }

    public char[][] grid() {
        return grid;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    private void fill(char c) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = c;
            }
        }
    }
}