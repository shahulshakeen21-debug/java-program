class Account {

    int accountNo;
    double balance;

    Account(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "", false);
    }

    void transfer(double amount,
            Account to,
            String remark) {
        transfer(amount, to, remark, false);
    }

    void transfer(double amount,
            Account to,
            boolean notifyBySms) {
        transfer(amount, to, "", notifyBySms);
    }

    void transfer(Account to, double amount) {
        // This is the same transaction,
        // but parameters are reversed.
        transfer(amount, to, "", false);
    }

    private void transfer(double amount,
            Account to,
            String remark,
            boolean notifyBySms) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (balance < amount) {
            System.out.println("Insufficient balance");
            return;
        }

        balance -= amount;
        to.balance += amount;

        System.out.println(
                "Transferred Rs." + amount +
                        " from " + accountNo +
                        " to " + to.accountNo +
                        " " + remark);

        if (notifyBySms) {
            System.out.println("SMS notification sent");
        }
    }

    void display() {
        System.out.println(
                "Account " + accountNo +
                        " Balance: Rs." + balance);
    }
}

public class AccountTest {

    public static void main(String[] args) {

        Account a = new Account(101, 10000);
        Account b = new Account(102, 5000);

        a.transfer(1000, b);
        a.transfer(500, b, "Payment");
        a.transfer(200, b, true);

        // Different parameter order
        a.transfer(b, 300);

        a.display();
        b.display();

        /*
         * transfer(100, acc)
         * means amount first, destination second.
         * 
         * transfer(acc, 100)
         * means destination first, amount second.
         * 
         * Although both work, having two signatures with
         * reversed parameter order can make code harder to read
         * and easier to misuse.
         */
    }
}