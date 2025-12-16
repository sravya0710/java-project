package imagegrid;

public class Region {
    private final int id;
    private final char value;
    private final int size;

    public Region(int id, char value, int size) {
        this.id = id;
        this.value = value;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Region{id=" + id + ", char=" + value + ", size=" + size + "}";
    }
}
