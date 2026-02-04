package Assingments.ass2.q3;

public class SavingsAccount extends Account{
    private final int interest = 5;
    private final double minBalanceAllowed = 5000;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(String name, int accountNumber, double accountBalance) {
        super(name, accountNumber, accountBalance);
    }

    public double getBalance() {
        double accountBalance = getAccountBalance();
        return accountBalance + (accountBalance*interest/100);
    }

    @Override
    public void withdraw(double amount) {

        if(amount > getAccountBalance()) {
            System.out.println("Withdrawal failed: Amount exceeds available balance");
        } else if(getAccountBalance() - amount < minBalanceAllowed) {
            System.out.println("Withdrawal failed: Minimum balance of ₹5000 must be maintained");
        } else {
            setAccountBalance(getAccountBalance() - amount);
            System.out.println("Amount withdrawn successfully");
        }
    }
}