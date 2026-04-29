package paint;

public abstract class AbstractShape implements Shape {
    @Override
    public Point scaleVertex(Point vertex, double ratio) {
        return vertex.scaleToCenter(center(), ratio);
    }

    @Override
    public Point rotateVertex(Point vertex, double angle) {
        return vertex.rotateAroundCenter(center(), angle);
    }
}
