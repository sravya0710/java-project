package imagegrid;

import imagegrid.neighborhood.Neighborhood;

import java.util.*;

public class Grid {

    private final int width;
    private final int height;
    private final char[][] cells;
    private boolean[][] visited;

    public Grid(char[][] data) {
        this.height = data.length;
        this.width = data.length > 0 ? data[0].length : 0;
        this.cells = new char[height][width];

        for (int y = 0; y < height; y++) {
            System.arraycopy(data[y], 0, cells[y], 0, width);
        }
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public char getCell(int x, int y) { return cells[y][x]; }
    public void setCell(int x, int y, char c) { cells[y][x] = c; }

    // 🔥 REGION DETECTION (BFS – ITERATIVE)
    public List<Region> detectRegions(Neighborhood neighborhood) {
        visited = new boolean[height][width];
        List<Region> regions = new ArrayList<>();
        int id = 1;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (!visited[y][x]) {
                    regions.add(bfs(x, y, id++, neighborhood));
                }
            }
        }
        return regions;
    }

    private Region bfs(int sx, int sy, int id, Neighborhood n) {
        char target = getCell(sx, sy);
        int size = 0;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sx, sy});
        visited[sy][sx] = true;

        while (!q.isEmpty()) {
            int[] p = q.poll();
            size++;

            for (int[] d : n.directions()) {
                int nx = p[0] + d[0];
                int ny = p[1] + d[1];

                if (nx >= 0 && ny >= 0 &&
                    nx < width && ny < height &&
                    !visited[ny][nx] &&
                    getCell(nx, ny) == target) {

                    visited[ny][nx] = true;
                    q.add(new int[]{nx, ny});
                }
            }
        }
        return new Region(id, target, size);
    }
}
