package task1;

public abstract class Figure3D implements Comparable<Figure3D> {
    private String name;

    public Figure3D(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getSurfaceArea();

    public abstract double getVolume();

    @Override
    public int compareTo(Figure3D other) {
        if (other == null) return 1;
        int byVolume = Double.compare(this.getVolume(), other.getVolume());
        if (byVolume != 0) return byVolume;
        return this.name.compareToIgnoreCase(other.name);
    }
}
