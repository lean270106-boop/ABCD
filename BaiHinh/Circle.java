package BaiHinh;

public class Circle extends Point {
    private double radius;

    public Circle() {
        super();
        this.radius = 0;
    }

    public Circle(int xValue, int yValue, double radiusValue) {
        super(xValue, yValue);
        setRadius(radiusValue);
    }

    public void setRadius(double radiusValue) {
        if (radiusValue >= 0) {
            this.radius = radiusValue;
        } else {
            this.radius = 0;
        }
    }

    public double getRadius() { return radius; }

    public double getDiameter() { return 2 * radius; }

    public double getCircumference() { return 2 * Math.PI * radius; }

    public double getArea() { return Math.PI * radius * radius; }

    public String toString() {
        return "Tọa độ tâm: " + super.toString() +
               ", Bán kính: " + radius;
    }
}
