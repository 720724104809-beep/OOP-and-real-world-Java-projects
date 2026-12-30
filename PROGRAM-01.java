import java.util.*;

class Account {
    private int accountNo;
    private String name;
    private double balance;

    Account(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        }
    }

    void display() {
        System.out.println("Account: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: Rs." + balance);
    }
}

public class BankManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Account number: ");
        int no = sc.nextInt();
        sc.nextLine();

        System.out.print("Account holder name: ");
        String name = sc.nextLine();

        System.out.print("Opening balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid opening balance!");
            sc.close();
            return;
        }

        Account account = new Account(no, name, balance);
        int choice;

        do {
            System.out.println("\n1.Deposit 2.Withdraw");
            System.out.println("3.Display 4.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Amount: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Amount: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    account.display();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
