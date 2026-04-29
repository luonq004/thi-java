package paint;

public class Line extends AbstractShape {
    private Point p1;
    private Point p2;

    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1() { return p1; }
    public Point getP2() { return p2; }

    @Override
    public double area() { return 0; }

    @Override
    public double perimeter() { return p1.distanceTo(p2); }

    /** Distance from point p to the line (distance from point to segment) */
    @Override
    public double distance(Point p) {
        double dx = p2.getX() - p1.getX();
        double dy = p2.getY() - p1.getY();
        double lenSq = dx * dx + dy * dy;
        if (lenSq == 0) return p.distanceTo(p1);
        double t = ((p.getX() - p1.getX()) * dx + (p.getY() - p1.getY()) * dy) / lenSq;
        t = Math.max(0, Math.min(1, t));
        Point closest = new Point(p1.getX() + t * dx, p1.getY() + t * dy);
        return p.distanceTo(closest);
    }

    @Override
    public Point center() {
        return new Point((p1.getX() + p2.getX()) / 2, (p1.getY() + p2.getY()) / 2);
    }

    @Override
    public void move(double dx, double dy) {
        p1.move(dx, dy);
        p2.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        Point c = center();
        Point np1 = p1.rotateAroundCenter(c, angle);
        Point np2 = p2.rotateAroundCenter(c, angle);
        p1.setX(np1.getX()); p1.setY(np1.getY());
        p2.setX(np2.getX()); p2.setY(np2.getY());
    }

    @Override
    public void zoom(double ratio) {
        Point c = center();
        Point np1 = p1.scaleToCenter(c, ratio);
        Point np2 = p2.scaleToCenter(c, ratio);
        p1.setX(np1.getX()); p1.setY(np1.getY());
        p2.setX(np2.getX()); p2.setY(np2.getY());
    }

    @Override
    public String toString() {
        return String.format("Line[%s -> %s, length=%.2f]", p1, p2, perimeter());
    }
}