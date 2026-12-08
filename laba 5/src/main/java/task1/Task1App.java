package task1;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Task1App {
    private static final String DATA_DIR = "data";

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        ArrayList<Cone> cones = readCones(Paths.get(DATA_DIR, "cones.txt"));
        ArrayList<Cube> cubes = readCubes(Paths.get(DATA_DIR, "cubes.txt"));
        ArrayList<Cylinder> cylinders = readCylinders(Paths.get(DATA_DIR, "cylinders.txt"));
        ArrayList<Sphere> spheres = readSpheres(Paths.get(DATA_DIR, "spheres.txt"));
        ArrayList<TriangularPyramid> pyramids = readPyramids(Paths.get(DATA_DIR, "pyramids.txt"));

        System.out.println("=== 1. ПРОЧИТАНІ ДАНІ З ФАЙЛІВ ===");
        printList("Конуси", cones);
        printList("Куби", cubes);
        printList("Циліндри", cylinders);
        printList("Сфери", spheres);
        printList("Трикутні піраміди", pyramids);

        Collections.sort(cones);
        Collections.sort(cubes);
        Collections.sort(cylinders);
        Collections.sort(spheres);
        Collections.sort(pyramids);

        System.out.println("\n=== 2. ВІДСОРТОВАНІ КОЛЕКЦІЇ (Comparable за об'ємом V) ===");
        printList("Конуси", cones);
        printList("Куби", cubes);
        printList("Циліндри", cylinders);
        printList("Сфери", spheres);
        printList("Трикутні піраміди", pyramids);

        Scanner scanner = new Scanner(System.in);
        System.out.println("\n=== 3. ДОДАВАННЯ ПО ОДНОМУ ЗАПИСУ З КЛАВІАТУРИ ===");
        cones.add(readConeFromConsole(scanner));
        cubes.add(readCubeFromConsole(scanner));
        cylinders.add(readCylinderFromConsole(scanner));
        spheres.add(readSphereFromConsole(scanner));
        pyramids.add(readPyramidFromConsole(scanner));

        Collections.sort(cones);
        Collections.sort(cubes);
        Collections.sort(cylinders);
        Collections.sort(spheres);
        Collections.sort(pyramids);

        System.out.println("\n=== 4. ПОВТОРНО ВІДСОРТОВАНІ КОЛЕКЦІЇ ПІСЛЯ ДОДАВАННЯ ===");
        printList("Конуси", cones);
        printList("Куби", cubes);
        printList("Циліндри", cylinders);
        printList("Сфери", spheres);
        printList("Трикутні піраміди", pyramids);

        ArrayList<Figure3D> allFigures = new ArrayList<>();
        allFigures.addAll(cones);
        allFigures.addAll(cubes);
        allFigures.addAll(cylinders);
        allFigures.addAll(spheres);
        allFigures.addAll(pyramids);

        Collections.sort(allFigures, new Figure3DSurfaceAreaComparator());

        System.out.println("\n=== 5. ЗАГАЛЬНИЙ ArrayList<Figure3D>, ВІДСОРТОВАНИЙ Comparator (за площею S) ===");
        printList("Усі фігури", allFigures);

        Path outPath = Paths.get(DATA_DIR, "sorted_figures.txt");
        writeFiguresToFile(outPath, allFigures);
        System.out.println("\nВідсортований список збережено у файл: " + outPath.toAbsolutePath());
    }

    private static <T> void printList(String title, List<T> list) {
        System.out.println("--- " + title + " ---");
        for (T item : list) {
            System.out.println("  " + item);
        }
    }

    private static List<String> readNonEmptyLines(Path path) {
        List<String> lines = new ArrayList<>();
        if (!Files.exists(path)) {
            System.err.println("Файл не знайдено: " + path + " (використано порожній список)");
            return lines;
        }
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Помилка читання файлу " + path + ": " + e.getMessage());
        }
        return lines;
    }

    private static ArrayList<Cone> readCones(Path path) {
        ArrayList<Cone> list = new ArrayList<>();
        for (String line : readNonEmptyLines(path)) {
            String[] parts = line.split("[,;\s]+");
            if (parts.length >= 2) {
                list.add(new Cone(Double.parseDouble(parts[0]), Double.parseDouble(parts[1])));
            }
        }
        return list;
    }

    private static ArrayList<Cube> readCubes(Path path) {
        ArrayList<Cube> list = new ArrayList<>();
        for (String line : readNonEmptyLines(path)) {
            String[] parts = line.split("[,;\s]+");
            if (parts.length >= 1) {
                list.add(new Cube(Double.parseDouble(parts[0])));
            }
        }
        return list;
    }

    private static ArrayList<Cylinder> readCylinders(Path path) {
        ArrayList<Cylinder> list = new ArrayList<>();
        for (String line : readNonEmptyLines(path)) {
            String[] parts = line.split("[,;\s]+");
            if (parts.length >= 2) {
                list.add(new Cylinder(Double.parseDouble(parts[0]), Double.parseDouble(parts[1])));
            }
        }
        return list;
    }

    private static ArrayList<Sphere> readSpheres(Path path) {
        ArrayList<Sphere> list = new ArrayList<>();
        for (String line : readNonEmptyLines(path)) {
            String[] parts = line.split("[,;\s]+");
            if (parts.length >= 1) {
                list.add(new Sphere(Double.parseDouble(parts[0])));
            }
        }
        return list;
    }

    private static ArrayList<TriangularPyramid> readPyramids(Path path) {
        ArrayList<TriangularPyramid> list = new ArrayList<>();
        for (String line : readNonEmptyLines(path)) {
            String[] parts = line.split("[,;\s]+");
            if (parts.length >= 2) {
                list.add(new TriangularPyramid(Double.parseDouble(parts[0]), Double.parseDouble(parts[1])));
            }
        }
        return list;
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine();
                if (val > 0) return val;
                System.out.println("Значення має бути додатним. Спробуйте ще раз.");
            } else {
                String bad = scanner.next();
                System.out.println("Некоректне число '" + bad + "'. Спробуйте ще раз.");
            }
        }
    }

    private static Cone readConeFromConsole(Scanner scanner) {
        System.out.println("Введіть новий Конус:");
        double r = readDouble(scanner, "  Радіус r: ");
        double h = readDouble(scanner, "  Висота h: ");
        return new Cone(r, h);
    }

    private static Cube readCubeFromConsole(Scanner scanner) {
        System.out.println("Введіть новий Куб:");
        double a = readDouble(scanner, "  Сторона a: ");
        return new Cube(a);
    }

    private static Cylinder readCylinderFromConsole(Scanner scanner) {
        System.out.println("Введіть новий Циліндр:");
        double r = readDouble(scanner, "  Радіус r: ");
        double h = readDouble(scanner, "  Висота h: ");
        return new Cylinder(r, h);
    }

    private static Sphere readSphereFromConsole(Scanner scanner) {
        System.out.println("Введіть нову Сферу:");
        double r = readDouble(scanner, "  Радіус r: ");
        return new Sphere(r);
    }

    private static TriangularPyramid readPyramidFromConsole(Scanner scanner) {
        System.out.println("Введіть нову Трикутну піраміду:");
        double a = readDouble(scanner, "  Сторона основи a: ");
        double h = readDouble(scanner, "  Висота h: ");
        return new TriangularPyramid(a, h);
    }

    private static void writeFiguresToFile(Path path, List<Figure3D> figures) {
        try {
            Files.createDirectories(path.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                for (Figure3D fig : figures) {
                    writer.write(fig.toString());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Помилка запису у файл " + path + ": " + e.getMessage());
        }
    }
}
