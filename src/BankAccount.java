public class BankAccount {
    private int accountNumber;
    private double balance;
    private String username;

    public BankAccount(int accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.username = username;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        else{
            return false;
        }
    }

    public boolean withdraw(double amount) {
        if(amount > 0 &&  this.balance >= amount){
            this.balance -= amount;
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    public String toString() {
        return String.format("Account Number: %d, Username: %s, Balance: %.2f",  accountNumber, username, balance);
    }
}
