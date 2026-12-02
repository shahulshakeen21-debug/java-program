
import java.util.Scanner;

class BankTransfer {

    // 1. NEFT
    void transfer(long accNo, double amount) {
        System.out.println("NEFT Transfer");
        System.out.println("Account No: " + accNo);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Fee: Rs.0");
    }

    // 2. UPI
    void transfer(String upiId, double amount) {
        System.out.println("UPI Transfer");

        if (amount > 100000) {
            System.out.println("Transfer Rejected");
        } else {
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Transfer Successful");
        }
    }

    // 3. IMPS / NEFT
    void transfer(long accNo, double amount, boolean immediate) {

        if (immediate) {
            double fee = 5 + (5 * 18 / 100.0);

            System.out.println("IMPS Transfer");
            System.out.println("Account No: " + accNo);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Fee: Rs." + fee);
        } else {
            transfer(accNo, amount);
        }
    }

    // 4. Mobile Wallet
    void transfer(String mobileNo, int amount) {
        System.out.println("Mobile Wallet Transfer");
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Amount: Rs." + amount);
    }
}

public class FundTransfer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankTransfer b = new BankTransfer();

        b.transfer(1234567890L, 50000.0);

        System.out.println();

        b.transfer("user@upi", 75000.0);

        System.out.println();

        b.transfer(1234567890L, 20000.0, true);

        System.out.println();

        b.transfer(1234567890L, 20000.0, false);

        System.out.println();

        b.transfer("9876543210", 2000);

        sc.close();
    }
}