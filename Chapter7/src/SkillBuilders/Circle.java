package SkillBuilders;

public class Circle {
    private double radius;

    // Part 1
    public Circle() {
        radius = 1.0;
    }

    public void setRadius(double newRadius) {
        radius = newRadius;
    }

    public double getRadius() {
        return radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double circumference() {
        return 2 * Math.PI * radius;
    }

    // Part 2
    public Circle(double r) {
        radius = r;
    }

    // Part 3
    public static void displayAreaFormula() {
        System.out.println("Circle Area Formula: A = pi * r^2");
    }

    // Part 4
    @Override
    public String toString() {
        return "Circle with radius: " + radius;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Circle) {
            Circle otherCircle = (Circle) obj;
            return this.radius == otherCircle.getRadius();
        }
        return false;
    }
}
