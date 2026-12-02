class Calculator {

    int add(int a, int b) {
        System.out.println("add(int, int)");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("add(double, double)");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("add(int, double)");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("add(int, int, int)");
        return a + b + c;
    }

    int add(int... values) {
        System.out.println("add(int...)");
        int sum = 0;

        for (int x : values)
            sum += x;

        return sum;
    }

    double area(double radius) {
        System.out.println("Circle area");
        return Math.PI * radius * radius;
    }

    double area(double length, double width) {
        System.out.println("Rectangle area");
        return length * width;
    }

    double area(double base, double height,
            boolean triangle) {

        System.out.println("Triangle area");
        return 0.5 * base * height;
    }
}

public class CalculatorTest {

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10.5, 20.5));
        System.out.println(c.add(10, 20.5));
        System.out.println(c.add(1, 2, 3));
        System.out.println(c.add(1, 2, 3, 4, 5));

        System.out.println(c.area(5));
        System.out.println(c.area(10, 20));
        System.out.println(c.area(10, 20, true));

        // add(5, 10L)
        // int can widen to long, but no matching long overload exists.
        // Therefore varargs is selected after applicable conversions
        // depending on available candidates.

        // add('a', 1)
        // char widens to int -> add(int, int)

        // add()
        // No arguments -> add(int...) varargs
        System.out.println(c.add());
    }
}