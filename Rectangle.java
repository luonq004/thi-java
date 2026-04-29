package paint;

public class Rectangle extends AbstractShape {
    private Point topLeft;
    private double width, height;

    public Rectangle(Point topLeft, double width, double height) {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() { return width * height; }

    @Override
    public double perimeter() { return 2 * (width + height); }

    @Override
    public Point center() {
        return new Point(topLeft.getX() + width / 2, topLeft.getY() + height / 2);
    }

    @Override
    public double distance(Point p) {
        double px = p.getX();
        double py = p.getY();
        double x1 = topLeft.getX();
        double y1 = topLeft.getY();
        double x2 = x1 + width;
        double y2 = y1 + height;

        double dx = Math.max(x1 - px, Math.max(0, px - x2));
        double dy = Math.max(y1 - py, Math.max(0, py - y2));
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public void move(double dx, double dy) {
        topLeft.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        // Rotate the top-left corner around center, then update position
        Point c = center();
        Point newTL = topLeft.rotateAroundCenter(c, angle);
        topLeft.setX(newTL.getX()); topLeft.setY(newTL.getY());
        // For axis-aligned rectangle, rotation might swap dimensions if angle is 90/270 degrees.
        // This is a simplified implementation.
    }

    @Override
    public void zoom(double ratio) {
        Point c = center();
        width *= ratio;
        height *= ratio;
        topLeft.setX(c.getX() - width / 2);
        topLeft.setY(c.getY() - height / 2);
    }

    /** Returns the 4 vertices of the rectangle */
    public Point[] vertices() {
        double x = topLeft.getX(), y = topLeft.getY();
        return new Point[]{
            new Point(x, y),
            new Point(x + width, y),
            new Point(x + width, y + height),
            new Point(x, y + height)
        };
    }

    @Override
    public String toString() {
        return String.format("Rectangle[topLeft=%s, w=%.2f, h=%.2f, area=%.2f, perimeter=%.2f]",
                topLeft, width, height, area(), perimeter());
    }
}