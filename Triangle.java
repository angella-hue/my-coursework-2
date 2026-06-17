public class Triangle extends Shape {

    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c)
            throws InvalidShapeException {

        if (a <= 0 || b <= 0 || c <= 0)
            throw new InvalidShapeException("Invalid sides");

        if (a + b <= c || a + c <= b || b + c <= a)
            throw new InvalidShapeException("Not a triangle");

        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getPerimeter() {
        return a + b + c;
    }

    public double getArea() {

        double s = getPerimeter() / 2;

        return Math.sqrt(
                s * (s - a) *
                (s - b) *
                (s - c));
    }

    public void resize(double factor) {

      if (factor <= 0)
         return;

        a = a * factor;
        b = b * factor;
        c = c * factor;
    }

    @Override
    public String toString() {
        return "Triangle";
    }
}
