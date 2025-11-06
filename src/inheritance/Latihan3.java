package shape;

// ----------------------------------------
// Abstract class: Shape
// ----------------------------------------
abstract class Shape {
    // Method abstrak — harus diimplementasikan oleh subclass
    abstract double area();
}

// ----------------------------------------
// Subclass: Triangle
// ----------------------------------------
class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

// ----------------------------------------
// Subclass: Rectangle
// ----------------------------------------
class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

// ----------------------------------------
// Subclass: Circle
// ----------------------------------------
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// ----------------------------------------
// Class utama (Main program)
// ----------------------------------------
public class Latihan3 {
    public static void main(String[] args) {
        // Membuat array berisi berbagai bentuk (Shape)
        Shape[] shapes = {
            new Triangle(10, 5),
            new Rectangle(8, 4),
            new Circle(7)
        };

        double totalArea = 0;

        // Iterasi setiap shape dan hitung total area
        for (Shape s : shapes) {
            System.out.println(s.getClass().getSimpleName() + " area = " + s.area());
            totalArea += s.area();
        }

        System.out.println("----------------------------");
        System.out.println("Total area dari semua shape = " + totalArea);
    }
}