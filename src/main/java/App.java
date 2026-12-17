public class App {
    public static double areaCircle(double r) {
        return 3.14 * r * r;
    }

    public static double areaSquare(double s) {
        return s * s;
    }

    public static void main(String[] args) {
        System.out.println("Area of Circle = " + areaCircle(5));
        System.out.println("Area of Square = " + areaSquare(4));
    }
}