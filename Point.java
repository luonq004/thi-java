package paint;

public class Point extends AbstractShape {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    /** Distance from this point to another point */
    public double distanceTo(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /** Scale: from vertex (this) to center */
    public Point scaleToCenter(Point center, double ratio) {
        double newX = center.x + ratio * (this.x - center.x);
        double newY = center.y + ratio * (this.y - center.y);
        return new Point(newX, newY);
    }

    /** Rotate: from vertex (this) around center with an angle (radian) */
    public Point rotateAroundCenter(Point center, double angle) {
        double dx = this.x - center.x;
        double dy = this.y - center.y;
        double newX = center.x + dx * Math.cos(angle) - dy * Math.sin(angle);
        double newY = center.y + dx * Math.sin(angle) + dy * Math.cos(angle);
        return new Point(newX, newY);
    }

    // --- Shape interface implementation ---

    @Override
    public double area() { return 0; }

    @Override
    public double perimeter() { return 0; }

    @Override
    public double distance(Point p) { return distanceTo(p); }

    @Override
    public void move(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void rotate(double angle) {
        // Point rotated around its own center doesn't change
    }

    @Override
    public void zoom(double ratio) {
        // Point zoomed doesn't change size
    }

    @Override
    public Point center() { return this; }

    @Override
    public String toString() {
        return String.format("Point(%.2f, %.2f)", x, y);
    }
}