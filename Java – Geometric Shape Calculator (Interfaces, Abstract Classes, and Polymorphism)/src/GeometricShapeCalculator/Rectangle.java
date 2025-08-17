package GeometricShapeCalculator;

public  class Rectangle extends Shape{
    private double length;
    private double width;

    // Constructor
    public Rectangle (double length,double Width) {
        super("Rectangle");
        this.length = length;
        this.width = Width;
    }

    // Calculate area
    @Override
    public double getArea (){
        return length*width;
    }
    // Calculate perimeter
    @Override
    public double getPerimeter(){
        return ((length + width) *2) ;
    }


    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

