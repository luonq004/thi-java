package paint;

public interface Shape {
    // Computation group
    double area();
    double perimeter();
    double distance(Point p);

    // Transformation group
    void move(double dx, double dy);
    void rotate(double angle);
    void zoom(double ratio);

    // Shape center
    Point center();

    // Scale/rotate from vertex to center
    Point scaleVertex(Point vertex, double ratio);
    Point rotateVertex(Point vertex, double angle);
}