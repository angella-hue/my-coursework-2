public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height)
            throws InvalidShapeException {

        if (width <= 0 || height <= 0)
            throw new InvalidShapeException("Invalid rectangle");

        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public void resize(double factor) {

        if (factor <= 0)
            return;

        width = width * factor;
        height = height * factor;
    }

    @Override
    public String toString() {
        return "Rectangle";
    }
}
