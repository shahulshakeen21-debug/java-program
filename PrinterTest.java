class Printer {

    void print(int x) {
        System.out.println("int: " + x);
    }

    void print(long x) {
        System.out.println("long: " + x);
    }

    void print(double x) {
        System.out.println("double: " + x);
    }

    void print(char x) {
        System.out.println("char: " + x);
    }

    void print(String x) {
        System.out.println("String: " + x);
    }

    void print(int[] x) {
        System.out.println("int array");
    }

    void print(Object x) {
        System.out.println("Object: " + x);
    }

    void print(String... x) {
        System.out.println("String varargs");

        for (String s : x)
            System.out.println(s);
    }
}

public class PrinterTest {

    public static void main(String[] args) {

        Printer p = new Printer();

        short s = 10;
        byte b = 20;
        float f = 5.5f;

        // short -> int widening
        p.print(s);

        // byte -> int widening
        p.print(b);

        // float -> double widening
        p.print(f);

        Integer i = 100;

        // Integer can unbox to int
        p.print(i);

        Character c = 'A';

        // Character can unbox to char
        p.print(c);

        // null
        // String is more specific than Object.
        p.print((String) null);

        // String varargs
        p.print("a", "b");

        // String[] directly matches String varargs
        p.print(new String[] { "a", "b" });
    }
}