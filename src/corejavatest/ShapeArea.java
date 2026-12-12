package corejavatest;

class Shape {
    void calculateArea() {
        System.out.println("Calculating Area");
    }
}
class Rectangle extends Shape {
    int length = 10;
    int breadth = 5;
    void calculateArea() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}
class Circle extends Shape {

    double radius = 7;

    @Override
    void calculateArea() {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}
public class ShapeArea {
    public static void main(String[] args) {
        Shape s;
        s = new Rectangle();
        s.calculateArea();
        s = new Circle();
        s.calculateArea();
    }
}
