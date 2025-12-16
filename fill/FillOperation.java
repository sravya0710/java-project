package imagegrid.fill;

import imagegrid.Grid;
import imagegrid.neighborhood.Neighborhood;

public abstract class FillOperation {
    public abstract void apply(Grid grid, int x, int y, char newChar, Neighborhood n);
}
