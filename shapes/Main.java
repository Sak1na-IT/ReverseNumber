package shapes;

public class Main {
    public static void main(String[] args){
        Circle circle = new Circle((double) 9.8);
        Rectangle rectangle = new Rectangle(4 , 6);
        Triangle triangle = new Triangle(6,8);

        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
        System.out.println("Triangle area: " + triangle.area());
    }
}
