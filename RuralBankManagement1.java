import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Abstract Class for BankAccount
abstract class BankAccount {
    protected String accountHolderName;
    protected String accountNumber;
    protected double balance;

    public BankAccount(String accountHolderName, String accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ". New Balance: " + balance);
    }

    public abstract void withdraw(double amount) throws InsufficientBalanceException;

    public void displayAccountDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// SavingsAccount Class with Interest
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountHolderName, String accountNumber, double balance, double interestRate) {
        super(accountHolderName, accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance for withdrawal.");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + ". Remaining Balance: " + balance);
    }

    public void addInterest() {
        balance += balance * (interestRate / 100);
        System.out.println("Interest added. New Balance: " + balance);
    }
}

// CurrentAccount Class with Overdraft Limit
class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountHolderName, String accountNumber, double balance, double overdraftLimit) {
        super(accountHolderName, accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance + overdraftLimit) {
            throw new InsufficientBalanceException("Withdrawal exceeds overdraft limit.");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + ". Remaining Balance: " + balance);
    }
}

// Custom Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Customer Class with Aggregation
class Customer {
    private String name;
    private List<BankAccount> accounts = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public void displayAccounts() {
        System.out.println("Customer: " + name);
        for (BankAccount account : accounts) {
            account.displayAccountDetails();
        }
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}

// Main Class with Console Interaction
public class RuralBankManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Customer customer = new Customer("Krisu Tandukar");

        SavingsAccount savings = new SavingsAccount("Krisu Tandukar", "1001", 5000, 5);
        CurrentAccount current = new CurrentAccount("Krisu Tandukar", "2001", 2000, 3000);

        customer.addAccount(savings);
        customer.addAccount(current);

        while (true) {
            System.out.println("\nWelcome to Rural Bank of Nepal");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Add Interest");
            System.out.println("4. View Accounts");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            if (choice == 5) {
                System.out.println("Thank you for using RBN!");
                break;
            }

            System.out.println("Select account (1: Savings, 2: Current): ");
            int accChoice = scanner.nextInt();
            BankAccount selectedAccount = (accChoice == 1) ? savings : current;

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    selectedAccount.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    try {
                        selectedAccount.withdraw(withdrawAmount);
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    if (selectedAccount instanceof SavingsAccount) {
                        ((SavingsAccount) selectedAccount).addInterest();
                    } else {
                        System.out.println("Interest cannot be added to Current Account.");
                    }
                    break;

                case 4:
                    customer.displayAccounts();
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }

        scanner.close();
    }
}
