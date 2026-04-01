public class Triangle extends Shape {
    double sideA, sideB, sideC;

    public Triangle(String color, double a, double b, double c) {
        super(color);
        this.sideA = a;
        this.sideB = b;
        this.sideC = c;
    }

    public double getArea() {
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    public double getPerimeter() {
        return sideA + sideB + sideC;
    }
}