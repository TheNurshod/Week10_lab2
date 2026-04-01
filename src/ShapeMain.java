public class ShapeMain {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[6];
        shapes[0] = new Circle("Red", 5);
        shapes[1] = new Rectangle("Blue", 4, 6);
        shapes[2] = new Triangle("Green", 3, 4, 5);
        shapes[3] = new Circle("Yellow", 7);
        shapes[4] = new Rectangle("Purple", 5, 8);
        shapes[5] = new Triangle("Orange", 6, 8, 10);

        for (Shape s : shapes) {
            s.displayInfo();
        }

        Shape largest = findLargest(shapes);
        System.out.println("Largest area shape: " + largest.getClass().getSimpleName());

        double total = 0;
        for (Shape s : shapes) {
            total += s.getArea();
        }
        System.out.println("Total combined area: " + total);
    }

    static Shape findLargest(Shape[] shapes) {
        Shape max = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > max.getArea()) {
                max = s;
            }
        }
        return max;
    }
}