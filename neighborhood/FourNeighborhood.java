package imagegrid.neighborhood;

public class FourNeighborhood implements Neighborhood {
    public int[][] directions() {
        return new int[][]{
            {1,0},{-1,0},{0,1},{0,-1}
        };
    }
}
