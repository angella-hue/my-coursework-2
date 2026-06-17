public class ShapeDrive {

    public static void printAreas(Shape[] shapes) {

 for (Shape s : shapes) {
                 System.out.println(s.getArea());
    }
    }

    public static Shape largest(Shape[] shapes) {

Shape biggest = shapes[0];

        for (Shape s : shapes) {

            if (s.getArea() > biggest.getArea()) {
                biggest = s;
            }
        }

        return biggest;
    }

    public static void main(String[] args) {

        try {

            Shape[] shapes = {
                new Circle(5),
     new Rectangle(4, 6),
        new Triangle(3, 4, 5)     };

 System.out.println("Areas");
           printAreas(shapes);

    System.out.println("Largest Shape: " + largest(shapes));


new Triangle(1, 2, 10); 
        } catch (InvalidShapeException e) {
 System.out.println(e.getMessage());

}
}
}
