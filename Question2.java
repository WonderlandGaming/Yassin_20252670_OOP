package yassin.s.practical.session.pkg10;

abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double calculateArea();

    public void displayInfo() {
        System.out.println("Color: " + color + ", Area: " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

public class Question2 {
    
    public static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle("Red", 5.0);
        shapes[1] = new Rectangle("Blue", 4.0, 6.0);

        for (Shape shape : shapes) {
            shape.displayInfo();
        }

        System.out.println(
            "Abstraction & Runtime Polymorphism: Shape defines the common contract " +
            "(getColor(), displayInfo(), and abstract calculateArea()) while hiding area " +
            "calculation details. At runtime, calling displayInfo() invokes the overridden " +
            "calculateArea() method matching each actual object's type (Circle or Rectangle) " +
            "through a Shape reference."
        );

        System.out.println(
            "Instantiating Shape directly: Writing 'new Shape(\"Green\");' causes a " +
            "compile-time error ('Shape is abstract; cannot be instantiated') because " +
            "abstract classes are incomplete blueprints and cannot be created directly."
        );
    }
    
}
