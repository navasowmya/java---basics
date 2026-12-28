interface Shape {
    double area();
}

class Circle implements Shape {
    public double area() { return 3.14 * 5 * 5; }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Shape s = new Circle();
        System.out.println("Area = " + s.area());
    }
}