package GeometricShapeCalculator;

import java.lang.reflect.Parameter;

public abstract class Shape implements Measurable {
    protected String name;


    //constructor
    public Shape(String name) {
        this.name = name;
    }

    // Getter method
    public String getName() {
        return name;
    }

    // Abstract Methods to be implemented by subclasses
    @Override
    public abstract double getArea();

    @Override
    public abstract double getPerimeter();

}

