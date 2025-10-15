import java.util.ArrayList;

public class Project2 {
    public static void main(String[] args) {

        ArrayList<Shape> ar = new ArrayList<Shape>();
        ar.add(new Circle(8));
        ar.add(new Rectangle(5, 10));

        for (Shape shape: ar) {
            System.out.println(shape.toString());
            System.out.println(shape.getArea());
            System.out.println(shape.getPerimeter());
        }
    }
}

abstract class Shape {
    abstract double getArea();
    abstract double getPerimeter();
}

class Circle extends Shape {

    private double radius;

    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI*Math.pow(this.radius, 2);
    }

    @Override
    public double getPerimeter() {
        return Math.PI*2*this.radius;
    }

    public String toString() {
        return "Circle [radius " + radius + "]";
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super();
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return this.width*this.height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (this.width + this.height);
    }

    public String toString() {
        return "Rectangle [width " + width + ", height " + height + "]";
    }
}