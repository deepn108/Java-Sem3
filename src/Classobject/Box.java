
package col;

public class Box {
    double length, breadth, height;

    Box(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
        this.height = 0;
    }

    Box(double length, double breadth, double height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    double area() {
        return length * breadth;
    }

    double volume() {
        return length * breadth * height;
    }

    public static void main(String[] args) {
        Box b1 = new Box(5, 3);
        System.out.println("Area: " + b1.area());
        System.out.println("Volume: " + b1.volume());

        Box b2 = new Box(5, 3, 2);
        System.out.println("Area: " + b2.area());
        System.out.println("Volume: " + b2.volume());
    }
}
