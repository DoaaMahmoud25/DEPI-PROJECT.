package GeometricShapeCalculator;

public class Circle extends Shape {
    private double radius;


    // Constructor
    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    // Override method from Measurable

    @Override

    public double getArea() {

        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;

    }

    public double getRadius() {
        return radius;
    }
}

