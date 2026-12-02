class Billing {

    static long toPaise(String rupees) {
        int dot = rupees.indexOf('.');

        if (dot == -1) {
            return Long.parseLong(rupees) * 100;
        }

        String whole = rupees.substring(0, dot);
        String decimal = rupees.substring(dot + 1);

        if (decimal.length() == 1)
            decimal += "0";

        return Long.parseLong(whole) * 100
                + Long.parseLong(decimal);
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        long rupees = paise / 100;
        long remainingPaise = paise % 100;

        return String.format("Rs. %d.%02d", rupees, remainingPaise);
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        long exact = a + b;

        System.out.println("0.10 + 0.20 = " + format(exact));

        long item1 = toPaise("100.00");
        long item2 = toPaise("250.50");
        long item3 = toPaise("99.99");

        long total = item1 + item2 + item3;

        System.out.println("Original total: " + format(total));

        long discount = applyDiscount(total, 12);
        System.out.println("After 12% discount: " + format(discount));

        long finalBill = addGst(discount, 18);
        System.out.println("After 18% GST: " + format(finalBill));
    }
}