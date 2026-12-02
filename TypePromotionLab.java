public class TypePromotionLab {

    static void showType(Byte x) {
        System.out.println("Type: Byte");
    }

    static void showType(Integer x) {
        System.out.println("Type: Integer");
    }

    static void showType(Float x) {
        System.out.println("Type: Float");
    }

    static void showType(Double x) {
        System.out.println("Type: Double");
    }

    static void showType(Character x) {
        System.out.println("Type: Character");
    }

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        Object result1 = a + b;
        System.out.println("byte + byte = " + result1);
        System.out.println("Actual type = "
                + result1.getClass().getSimpleName());

        char c = 'A';
        int d = 10;

        Object result2 = c + d;
        System.out.println("\nchar + int = " + result2);
        System.out.println("Actual type = "
                + result2.getClass().getSimpleName());

        double x = 10;
        x *= 2.5;

        System.out.println("\nx *= 2.5 = " + x);
        System.out.println("Type = "
                + ((Object)x).getClass().getSimpleName());

        int p = 5;
        int q = 2;

        Object integerDivision = p / q;
        Object floatingDivision = p / 2.0;

        System.out.println("\n5 / 2 = " + integerDivision);
        System.out.println("Type = "
                + integerDivision.getClass().getSimpleName());

        System.out.println("5 / 2.0 = " + floatingDivision);
        System.out.println("Type = "
                + floatingDivision.getClass().getSimpleName());

        int large = 16777217;
        float f = large;

        System.out.println("\nOriginal int = " + large);
        System.out.println("After int to float = " + f);
    }
}