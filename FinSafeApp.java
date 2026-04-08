import java.util.*;
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}
class Account {
    private String name;
    private double balance;
    private ArrayList<Double> history = new ArrayList<>();

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amt) {
        if (amt <= 0) {
            System.out.println("Enter valid amount");
            return;
        }
        balance += amt;
        addHistory(amt);
        System.out.println("Amount deposited: " + amt);
    }

    void withdraw(double amt) throws InsufficientFundsException {
        if (amt <= 0) {
            System.out.println("Enter valid amount");
            return;
        }
        if (amt > balance) {
            throw new InsufficientFundsException("Not enough balance");
        }
        balance -= amt;
        addHistory(-amt);
        System.out.println("Amount withdrawn: " + amt);
    }

    void addHistory(double amt) {
        if (history.size() == 5) {
            history.remove(0);
        }
        history.add(amt);
    }

    void printMiniStatement() {
        System.out.println("Last transactions:");
        for (double t : history) {
            System.out.println(t);
        }
        System.out.println("Balance: " + balance);
    }
}
public class FinSafeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account("User", 1000);

        while (true) {
            System.out.println("\n1.Deposit  2.Withdraw  3.History  4.Exit");
            int ch = sc.nextInt();

            try {
                if (ch == 1) {
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    acc.deposit(amt);

                } else if (ch == 2) {
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    acc.withdraw(amt);

                } else if (ch == 3) {
                    acc.printMiniStatement();

                } else if (ch == 4) {
                    System.out.println("Bye");
                    break;

                } else {
                    System.out.println("Invalid option");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        sc.close();
    }
}