package paint;

public class Circle extends AbstractShape {
    private Point centerPoint;
    private double radius;

    public Circle(Point center, double radius) {
        this.centerPoint = center;
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override
    public double area() { return Math.PI * radius * radius; }

    @Override
    public double perimeter() { return 2 * Math.PI * radius; }

    @Override
    public double distance(Point p) {
        return Math.max(0, p.distanceTo(centerPoint) - radius);
    }

    @Override
    public Point center() { return centerPoint; }

    @Override
    public void move(double dx, double dy) {
        centerPoint.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        // Circle is rotationally symmetric
    }

    @Override
    public void zoom(double ratio) {
        radius *= ratio;
    }

    @Override
    public String toString() {
        return String.format("Circle[center=%s, r=%.2f, area=%.2f, perimeter=%.2f]",
                centerPoint, radius, area(), perimeter());
    }
}