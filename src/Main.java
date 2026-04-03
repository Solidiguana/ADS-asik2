import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    private LinkedList<BankAccount> accounts = new LinkedList<>(); //for task 1
    private Stack<String> transactionHistory = new Stack<>(); //for task 3
    private Queue<String> billQueue = new LinkedList<>(); //for task 4
    private Queue<BankAccount> accountRequests = new LinkedList<>(); //for task 5
    private Scanner scanner = new Scanner(System.in);


    private BankAccount searchAccount(String username) {
        for (BankAccount acc : accounts) {
            if (acc.getUsername().equalsIgnoreCase(username)) {
                return acc;
            }
        }
        return null;
    }

    private void processDeposit() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        BankAccount acc = searchAccount(username);

        if (acc != null) {
            System.out.print("Deposit amount: ");
            double amount = scanner.nextDouble();
            if(acc.deposit(amount)){
                System.out.println("New balance: " + acc.getBalance());
                transactionHistory.push("Deposit " + amount + " to " + username);
            } else{
                System.out.println("Insufficient Amount of Deposit");
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    private void processWithdraw() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        BankAccount acc = searchAccount(username);

        if (acc != null) {
            System.out.print("Withdraw amount: ");
            double amount = scanner.nextDouble();
            if (acc.withdraw(amount)) {
                System.out.println("New balance: " + acc.getBalance());
                transactionHistory.push("Withdraw " + amount + " from " + username);
            } else {
                System.out.println("Insufficient Balance.");
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    private void bankMenu(){
        System.out.println("\n--- Bank Menu ---");
        System.out.println("1 - Submit account opening request");
        System.out.println("2 - Deposit money");
        System.out.println("3 - Withdraw money");
        System.out.println("4 - Add bill payment");
        System.out.println("5 - Undo last transaction");
        System.out.println("6 - View last transaction");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        switch(choice){
            case 1:
                System.out.print("Enter new username: ");
                String name = scanner.next();
                System.out.print("Enter initial deposit: ");
                double initBal = scanner.nextDouble();
                int accNum = (int)(System.currentTimeMillis() % 1000);
                accountRequests.add(new BankAccount(accNum, name, initBal));
                System.out.println("Request submitted. Wait for Admin approval.");
                break;
            case 2:
                processDeposit();
                break;
            case 3:
                processWithdraw();
                break;
            case 4:
                System.out.print("Enter bill name (e.g., Electricity_Bill): ");
                String bill = scanner.next();
                billQueue.add(bill);
                System.out.println("Added: " + bill);
                transactionHistory.push("Bill added: " + bill);
                break;
            case 5:
                if (!transactionHistory.isEmpty()) {
                    System.out.println("Undo -> " + transactionHistory.pop() + " removed from history.");
                } else {
                    System.out.println("No transactions to undo.");
                }
                break;
            case 6:
                if (!transactionHistory.isEmpty()) {
                    System.out.println("Last transaction (Peek): " + transactionHistory.peek());
                    System.out.println("\n Full Transaction History (Newest to Oldest)");
                    for (int i = transactionHistory.size() - 1; i >= 0; i--) {
                        System.out.println(transactionHistory.get(i));
                    }
                } else {
                    System.out.println("No history.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void atmMenu(){
        System.out.println("\n--- ATM Menu ---");
        System.out.println("1 - Balance enquiry");
        System.out.println("2 - Withdraw money");
        System.out.print("Choose: ");

        int choice = scanner.nextInt();
        switch(choice){
            case 1:
                System.out.print("Enter username: ");
                String username = scanner.next();
                BankAccount acc = searchAccount(username);
                if (acc != null) {
                    System.out.println("Balance for " + acc.getUsername() + ": " + acc.getBalance());
                } else {
                    System.out.println("Account not found.");
                }
                processDeposit();
                break;
            case 2:
                processWithdraw();
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }

    }

    private void adminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1 - View and process account requests");
        System.out.println("2 - View and process bill payments");
        System.out.println("3 - View all active accounts");
        System.out.print("Choose: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                if (accountRequests.isEmpty()) {
                    System.out.println("No pending requests.");
                } else {
                    System.out.println("Current Pending Requests:");
                    for (BankAccount req : accountRequests) {
                        System.out.println("- " + req.getUsername() + " (Deposit: " + req.getBalance() + ")");
                    }

                    System.out.print("Approve the first request in queue? (y/n): ");
                    if (scanner.next().equalsIgnoreCase("y")) {
                        BankAccount newAcc = accountRequests.poll();
                        accounts.add(newAcc);
                        System.out.println("Account approved and added to main bank: " + newAcc.getUsername());
                    } else {
                        System.out.println("Action canceled.");
                    }
                }
                break;
            case 2:
                if (billQueue.isEmpty()) {
                    System.out.println("No pending bills.");
                } else {
                    System.out.println("Current Bill Queue: " + billQueue);

                    System.out.print("Process the next bill? (y/n): ");
                    if (scanner.next().equalsIgnoreCase("y")) {
                        System.out.println("Processing: " + billQueue.poll());
                        System.out.println("Remaining bills: " + billQueue);
                    } else {
                        System.out.println("Action canceled.");
                    }
                }
                break;
            case 3:
                if (accounts.isEmpty()) {
                    System.out.println("No active accounts.");
                } else {
                    System.out.println("Accounts List:");
                    for (int i = 0; i < accounts.size(); i++) {
                        System.out.println((i + 1) + ". " + accounts.get(i).toString());
                    }
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void startMenu(){
        while(true){
            System.out.println("\n--- Main Menu ---");
            System.out.println("1 - Enter Bank");
            System.out.println("2 - Enter ATM");
            System.out.println("3 - Admin Area");
            System.out.println("4 - Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    bankMenu();
                    break;
                case 2:
                    atmMenu();
                    break;
                case 3:
                    adminMenu();
                    break;
                case 4:
                    System.out.println("Exiting system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void runTask6() {
        System.out.println("Task 6");
        BankAccount[] predefinedAccounts = new BankAccount[3];
        predefinedAccounts[0] = new BankAccount(001, "Ali", 150000);
        predefinedAccounts[1] = new BankAccount(002, "Sara", 220000);
        predefinedAccounts[2] = new BankAccount(003, "John", 50000);

        System.out.println("Predefined Accounts:");
        for (BankAccount acc : predefinedAccounts) {
            System.out.println(acc.toString());
        }
        System.out.println("Now application: ");
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.runTask6();
        main.startMenu();
    }
}
