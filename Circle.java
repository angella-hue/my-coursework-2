public class Circle extends Shape {

    private double radius;

    public Circle(double radius)
            throws InvalidShapeException {

        if (radius <= 0)
            throw new InvalidShapeException("Invalid radius");

        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public void resize(double factor) {

        if (factor <= 0)
            return;

        radius = radius * factor;
    }

    @Override
    public String toString() {
        return "Circle Radius = " + radius;
    }
}