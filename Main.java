package imagegrid;

import imagegrid.factory.FileFactory;
import imagegrid.neighborhood.FourNeighborhood;

public class Main {
    public static void main(String[] args) throws Exception {

        Grid grid = FileFactory.fromAsciiFile("grid.txt");

        System.out.println("Image Grid Analyzer (ASCII Matrix)");
        System.out.println("Grid loaded successfully\n");

        var regions = grid.detectRegions(new FourNeighborhood());

        for (Region r : regions) {
            System.out.println(r);
        }
    }
}
