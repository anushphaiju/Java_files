class Shape {
    String color;
    Shape(String color) {
        this.color = color;
    }
    void printArea() {}
}
class Rectangle extends Shape {
    double length, width;
    Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    void printArea() {
        System.out.println("Rectangle (" + color + ") Area: " + (length * width));
    }
}
class Square extends Shape {
    double side;
    Square(String color, double side) {
        super(color);
        this.side = side;
    }
    void printArea() {
        System.out.println("Square (" + color + ") Area: " + (side * side));
    }
}

public class Task6 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle("Blue", 10, 5);
        Square s = new Square("Red", 4);
        r.printArea();
        s.printArea();
    }
}