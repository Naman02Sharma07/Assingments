package ass2;

public class q1 {

    private double radius;

    public q1() {
        radius = 1.0;   // default radius
    }

    public q1(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            this.radius = 1.0;  // default if invalid
        }
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius must be positive.");
        }
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    public static void main(String[] args) {

        // First circle (default)
        q1 c1 = new q1();
        System.out.println("Circle 1");
        System.out.println("Radius: " + c1.getRadius());
        System.out.println("Area: " + c1.getArea());
        System.out.println("Circumference: " + c1.getCircumference());

        System.out.println();

        q1 c2 = new q1(5);
        System.out.println("Circle 2");
        System.out.println("Radius: " + c2.getRadius());
        System.out.println("Area: " + c2.getArea());
        System.out.println("Circumference: " + c2.getCircumference());

        System.out.println();

        q1 c3 = new q1(-3);
        System.out.println("Circle 3");
        System.out.println("Radius: " + c3.getRadius());
        System.out.println("Area: " + c3.getArea());
        System.out.println("Circumference: " + c3.getCircumference());
    }
}



