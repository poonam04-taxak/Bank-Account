import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Account {
    protected String accNumber;
    protected String accHolder;
    protected double balance;
    protected List<String> transactionHistory;

    public Account(String accNumber, String accHolder, double balance){
        this.accNumber = accNumber;
        this.accHolder = accHolder;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public void deposit(double amount){
        if(amount >0){
            balance +=amount;
            transactionHistory.add("Deposited: Rs " + amount);
            System.out.println(" Successfully deposited Rs: " + amount);

        }
        else{
              System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            transactionHistory.add("Withdrawn: Rs: " + amount);
            System.out.println("Successfully withdrawn Rs: " + amount);
        }
        else{
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void displayBalance(){
          System.out.println(" Current Balance: Rs: " + balance);
 
        }

        public void showTransactionHistory(){
             System.out.println("\nTransaction History:");
                if(transactionHistory.isEmpty()){
                     System.out.println("(No transactions yet)");
                }
                else{
                     for (String t : transactionHistory) {
                System.out.println("- " + t);
                }
            }
        }
}

// Child Class - SavingsAccount (inherits from Account)
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Overriding method
    @Override
    public void deposit(double amount) {
        super.deposit(amount);
        double interest = amount * (interestRate / 100);
        balance += interest;
        transactionHistory.add("Interest Added: Rs " + interest);
        System.out.println("Interest of Rs " + interest + " added!");
    }
}

// Main Class
public class BankAccountApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SavingsAccount account = new SavingsAccount("ACC1001", "Poonam Taxak", 5000, 2.5);

        int choice;
        System.out.println("Welcome to Bank Account Simulation");
        System.out.println("------------------------------------");

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;
                case 3:
                    account.displayBalance();
                    break;
                case 4:
                    account.showTransactionHistory();
                    break;
                case 5:
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}