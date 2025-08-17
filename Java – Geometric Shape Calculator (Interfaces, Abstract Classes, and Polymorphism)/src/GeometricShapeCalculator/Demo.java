package GeometricShapeCalculator;


public class Demo {
    public static void main(String[] args) {
        Circle circle1 = new Circle(5.0);
        Rectangle rectangle1 = new Rectangle(4.0,6.0);
        Circle circle2 = new Circle(2.5);

        Shape [] Shapes = {circle1,rectangle1,circle2};

        System.out.println("Geometric Shape Calculator Demo");
        System.out.println("--- Calculating Area and Perimeter for Various Shapes ---");

        for (Shape shape: Shapes){

            System.out.println("Shape: "+ shape.getName());
            System.out.printf("Area: %.2f\n",shape.getArea());
            System.out.printf("Perimeter: %.2f\n", shape.getPerimeter());
            System.out.println("------------------------");

        }

        //Specific Shape Details
        System.out.println("Specific Shape Details");
        System.out.println("Circle 1 Radius: " + circle1.getRadius());
        System.out.println("Rectangle 1 Length: "+ rectangle1.getLength() + ",Width: " + rectangle1.getWidth());


             System.out.println("------------------------");
             System.out.println("End of Demo" );
    }
}
