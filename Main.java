package paint;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// LuongVQ - V5250469

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Shape> shapeList = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printSeparator("PAINT APPLICATION MENU");
            System.out.println("1. Add Circle");
            System.out.println("2. Add Triangle");
            System.out.println("3. Add Rectangle");
            System.out.println("4. Add Line");
            System.out.println("5. List all shapes");
            System.out.println("6. Transformations (Move/Rotate/Zoom)");
            System.out.println("7. Statistics (Area/Perimeter)");
            System.out.println("8. Generate Random Shapes");
            System.out.println("9. Calculate Distance to a Point");
            System.out.println("0. Exit");
            System.out.print("\nChoose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> addCircle();
                case "2" -> addTriangle();
                case "3" -> addRectangle();
                case "4" -> addLine();
                case "5" -> listShapes();
                case "6" -> transformationsMenu();
                case "7" -> showStatistics();
                case "8" -> generateRandom();
                case "9" -> calculateDistance();
                case "0" -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    // ======================= ADD SHAPES =======================

    private static void addCircle() {
        System.out.println("\n--- Add Circle ---");
        Point center = readPoint("Enter center");
        double radius = readDouble("Enter radius: ");
        shapeList.add(new Circle(center, radius));
        System.out.println("Circle added successfully.");
    }

    private static void addTriangle() {
        System.out.println("\n--- Add Triangle ---");
        Point a = readPoint("Enter vertex A");
        Point b = readPoint("Enter vertex B");
        Point c = readPoint("Enter vertex C");
        shapeList.add(new Triangle(a, b, c));
        System.out.println("Triangle added successfully.");
    }

    private static void addRectangle() {
        System.out.println("\n--- Add Rectangle ---");
        Point topLeft = readPoint("Enter top-left corner");
        double width = readDouble("Enter width: ");
        double height = readDouble("Enter height: ");
        shapeList.add(new Rectangle(topLeft, width, height));
        System.out.println("Rectangle added successfully.");
    }

    private static void addLine() {
        System.out.println("\n--- Add Line ---");
        Point p1 = readPoint("Enter start point");
        Point p2 = readPoint("Enter end point");
        shapeList.add(new Line(p1, p2));
        System.out.println("Line added successfully.");
    }

    // ======================= LIST & STATS =======================

    private static void listShapes() {
        printSeparator("LIST OF SHAPES");
        if (shapeList.isEmpty()) {
            System.out.println("No shapes in the list.");
            return;
        }
        for (int i = 0; i < shapeList.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, shapeList.get(i));
        }
    }

    private static void showStatistics() {
        printSeparator("STATISTICS");
        if (shapeList.isEmpty()) {
            System.out.println("No shapes to calculate statistics.");
            return;
        }

        double totalPerimeter = shapeList.stream().mapToDouble(Shape::perimeter).sum();
        double totalArea = shapeList.stream().mapToDouble(Shape::area).sum();

        System.out.printf("Total perimeter: %.2f%n", totalPerimeter);
        System.out.printf("Total area:      %.2f%n", totalArea);

        shapeList.stream().max(Comparator.comparingDouble(Shape::area)).ifPresent(s -> 
            System.out.println("Max area shape:  " + s));
        
        shapeList.stream()
                .filter(s -> s.area() > 0)
                .min(Comparator.comparingDouble(Shape::area))
                .ifPresent(s -> System.out.println("Min area shape:  " + s));
    }

    private static void generateRandom() {
        System.out.print("How many shapes to generate? ");
        try {
            int n = Integer.parseInt(scanner.nextLine());
            shapeList.addAll(generateRandomShapes(n));
            System.out.println(n + " random shapes added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    private static void calculateDistance() {
        if (shapeList.isEmpty()) {
            System.out.println("No shapes available.");
            return;
        }
        listShapes();
        System.out.print("\nSelect shape index: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            if (idx < 0 || idx >= shapeList.size()) {
                System.out.println("Invalid index.");
                return;
            }
            Point p = readPoint("Enter the query point");
            double dist = shapeList.get(idx).distance(p);
            System.out.printf("Distance from %s to %s is: %.2f%n", 
                shapeList.get(idx).getClass().getSimpleName(), p, dist);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    // ======================= TRANSFORMATIONS =======================

    private static void transformationsMenu() {
        if (shapeList.isEmpty()) {
            System.out.println("No shapes to transform.");
            return;
        }

        listShapes();
        System.out.print("\nSelect shape index to transform (1-" + shapeList.size() + ") or 0 to go back: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            if (idx == -1) return;
            if (idx < 0 || idx >= shapeList.size()) {
                System.out.println("Invalid index.");
                return;
            }

            Shape s = shapeList.get(idx);
            System.out.println("Selected: " + s);
            System.out.println("1. Move");
            System.out.println("2. Rotate");
            System.out.println("3. Zoom");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    double dx = readDouble("Enter dx: ");
                    double dy = readDouble("Enter dy: ");
                    s.move(dx, dy);
                    System.out.println("Moved: " + s);
                }
                case "2" -> {
                    double angleDeg = readDouble("Enter rotation angle (degrees): ");
                    s.rotate(Math.toRadians(angleDeg));
                    System.out.println("Rotated: " + s);
                }
                case "3" -> {
                    double ratio = readDouble("Enter zoom ratio: ");
                    s.zoom(ratio);
                    System.out.println("Zoomed: " + s);
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    // ======================= HELPERS =======================

    private static Point readPoint(String prompt) {
        System.out.println(prompt + ":");
        double x = readDouble("  x: ");
        double y = readDouble("  y: ");
        return new Point(x, y);
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Try again.");
            }
        }
    }

    private static void printSeparator(String title) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }

    static List<Shape> generateRandomShapes(int n) {
        List<Shape> list = new ArrayList<>();
        Random rnd = new Random();
        for (int i = 0; i < n; i++) {
            int type = rnd.nextInt(4);
            double x = round(rnd.nextDouble() * 10);
            double y = round(rnd.nextDouble() * 10);
            switch (type) {
                case 0 -> list.add(new Circle(new Point(x, y), round(1 + rnd.nextDouble() * 5)));
                case 1 -> list.add(new Triangle(new Point(x, y), 
                                                new Point(x + round(rnd.nextDouble() * 6), y),
                                                new Point(x + round(rnd.nextDouble() * 4), y + round(1 + rnd.nextDouble() * 4))));
                case 2 -> list.add(new Rectangle(new Point(x, y), round(2 + rnd.nextDouble() * 6), round(1 + rnd.nextDouble() * 4)));
                case 3 -> list.add(new Line(new Point(x, y), new Point(x + round(rnd.nextDouble() * 8), y + round(rnd.nextDouble() * 8))));
            }
        }
        return list;
    }

    static double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}