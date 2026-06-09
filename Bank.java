class BankAccount {
    private int balance;
    //setter
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid  amount");
        }
    }

    // Withdraw
    public void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient balance");
        } 
        else {
            balance = balance - amount;
            System.out.println(amount + " withdrawn successfully");
        }
    }
    // Getter
    public int getBalance() {
        return balance;
    }
}
public class Bank {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        b1.deposit(5000);
        System.out.println("Balance: " + b1.getBalance());
        b1.withdraw(2000);
        System.out.println("Balance after withdrawal: " + b1.getBalance());

        
    }
}