package paint;

public class Triangle extends AbstractShape {
    private Point a, b, c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double perimeter() {
        return a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
    }

    @Override
    public double area() {
        // Heron's formula
        double ab = a.distanceTo(b), bc = b.distanceTo(c), ca = c.distanceTo(a);
        double s = (ab + bc + ca) / 2;
        return Math.sqrt(s * (s - ab) * (s - bc) * (s - ca));
    }

    @Override
    public Point center() {
        return new Point((a.getX() + b.getX() + c.getX()) / 3,
                         (a.getY() + b.getY() + c.getY()) / 3);
    }

    @Override
    public double distance(Point p) {
        Line edge1 = new Line(a, b);
        Line edge2 = new Line(b, c);
        Line edge3 = new Line(c, a);
        double d1 = edge1.distance(p);
        double d2 = edge2.distance(p);
        double d3 = edge3.distance(p);
        return Math.min(d1, Math.min(d2, d3));
    }

    @Override
    public void move(double dx, double dy) {
        a.move(dx, dy);
        b.move(dx, dy);
        c.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        Point c0 = center();
        Point na = a.rotateAroundCenter(c0, angle);
        Point nb = b.rotateAroundCenter(c0, angle);
        Point nc = c.rotateAroundCenter(c0, angle);
        a.setX(na.getX()); a.setY(na.getY());
        b.setX(nb.getX()); b.setY(nb.getY());
        c.setX(nc.getX()); c.setY(nc.getY());
    }

    @Override
    public void zoom(double ratio) {
        Point c0 = center();
        Point na = a.scaleToCenter(c0, ratio);
        Point nb = b.scaleToCenter(c0, ratio);
        Point nc = c.scaleToCenter(c0, ratio);
        a.setX(na.getX()); a.setY(na.getY());
        b.setX(nb.getX()); b.setY(nb.getY());
        c.setX(nc.getX()); c.setY(nc.getY());
    }

    @Override
    public String toString() {
        return String.format("Triangle[A=%s, B=%s, C=%s, area=%.2f, perimeter=%.2f]",
                a, b, c, area(), perimeter());
    }
}