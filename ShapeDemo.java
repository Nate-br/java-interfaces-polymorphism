interface Shape {
    double calculateArea();
}

class Circle implements Shape {
    private double radius;

    Circle(double r) {
        radius = r;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private double length, width;

    Rectangle(double a, double b) {
        length = a;
        width = b;
    }

    public double calculateArea() {
        return length * width;
    }
}

class Triangle implements Shape {
    private double base, height;

    Triangle(double a, double b) {
        base = a;
        height = b;
    }

    public double calculateArea() {
        return base * height / 2;
    }
}

public class ShapeDemo {
    public static void main(String args[]) {
        Shape s[] = new Shape[3];
        s[0] = new Circle(3);
        s[1] = new Rectangle(9, 5);
        s[2] = new Triangle(10, 8);

        for (int i = 0; i < s.length; i++) {
            System.out.println("Area is " + s[i].calculateArea());
        }
    }
}
