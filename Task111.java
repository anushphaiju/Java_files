interface Task11Shape {
    double calculateArea();
    double calculatePerimeter();
}

class Task11Circle implements Task11Shape {
    double radius;

    Task11Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Task11Rectangle implements Task11Shape {
    double length;
    double width;

    Task11Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}

public class Task111 {
    public static void main(String[] args) {

        Task11Circle c = new Task11Circle(5);
        Task11Rectangle r = new Task11Rectangle(10, 5);

        System.out.println("Circle:");
        System.out.println("Area: " + c.calculateArea());
        System.out.println("Perimeter: " + c.calculatePerimeter());

        System.out.println("\nRectangle:");
        System.out.println("Area: " + r.calculateArea());
        System.out.println("Perimeter: " + r.calculatePerimeter());
    }
}