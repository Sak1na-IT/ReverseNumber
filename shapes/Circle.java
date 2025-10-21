package shapes;

public class Circle extends Shape {
    double radius;

    public Circle(Double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
            return Math.PI * radius * radius;
    }
}
