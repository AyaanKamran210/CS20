package SkillBuilders;

public class Rectangle {
    private double width;
    private double height;

    // Part 1
    public Rectangle() {
        width = 1.0;
        height = 1.0;
    }

    public Rectangle(double w, double h) {
        width = w;
        height = h;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    // Part 2
    public static void displayAreaFormula() {
        System.out.println("Rectangle Area Formula: A = length * width");
    }

    // Part 3
    @Override
    public String toString() {
        return "Rectangle with width: " + width + " and height: " + height;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Rectangle) {
            Rectangle otherRect = (Rectangle) obj;
            return (this.width == otherRect.width && this.height == otherRect.height);
        }
        return false;
    }
}
