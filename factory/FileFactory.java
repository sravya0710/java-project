package imagegrid.factory;

import imagegrid.Grid;
import imagegrid.exception.InvalidGridException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class FileFactory {

    private FileFactory() {}

    public static Grid fromAsciiFile(String path) throws Exception {
        List<String> lines = Files.readAllLines(Path.of(path));

        if (lines.isEmpty())
            throw new InvalidGridException("Empty grid file");

        int cols = lines.get(0).length();
        char[][] data = new char[lines.size()][cols];

        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).length() != cols)
                throw new InvalidGridException("Grid not rectangular");
            data[i] = lines.get(i).toCharArray();
        }
        return new Grid(data);
    }
}
