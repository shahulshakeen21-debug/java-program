import java.util.Scanner;

class HexadecimalSubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal number: ");
        String h1 = sc.nextLine();

        System.out.print("Enter second hexadecimal number: ");
        String h2 = sc.nextLine();

        int n1 = Integer.parseInt(h1, 16);
        int n2 = Integer.parseInt(h2, 16);

        int difference = n1 - n2;

        System.out.println("Result in decimal: " + difference);
    }
}