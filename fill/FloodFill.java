package imagegrid.fill;

import imagegrid.Grid;
import imagegrid.neighborhood.Neighborhood;
import java.util.Stack;

public class FloodFill extends FillOperation {

    public void apply(Grid grid, int x, int y, char newChar, Neighborhood n) {
        char old = grid.getCell(x, y);
        if (old == newChar) return;

        Stack<int[]> st = new Stack<>();
        st.push(new int[]{x, y});
        grid.setCell(x, y, newChar);

        while (!st.isEmpty()) {
            int[] p = st.pop();
            for (int[] d : n.directions()) {
                int nx = p[0] + d[0];
                int ny = p[1] + d[1];

                if (nx >= 0 && ny >= 0 &&
                    nx < grid.getWidth() && ny < grid.getHeight() &&
                    grid.getCell(nx, ny) == old) {

                    grid.setCell(nx, ny, newChar);
                    st.push(new int[]{nx, ny});
                }
            }
        }
    }
}
