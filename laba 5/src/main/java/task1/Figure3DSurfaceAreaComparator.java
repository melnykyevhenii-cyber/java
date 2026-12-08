package task1;

import java.util.Comparator;

public class Figure3DSurfaceAreaComparator implements Comparator<Figure3D> {
    @Override
    public int compare(Figure3D f1, Figure3D f2) {
        if (f1 == f2) return 0;
        if (f1 == null) return -1;
        if (f2 == null) return 1;
        int byArea = Double.compare(f1.getSurfaceArea(), f2.getSurfaceArea());
        if (byArea != 0) return byArea;
        int byVolume = Double.compare(f1.getVolume(), f2.getVolume());
        if (byVolume != 0) return byVolume;
        return f1.getName().compareToIgnoreCase(f2.getName());
    }
}
