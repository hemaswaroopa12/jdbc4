public class BankAccount {

    private int accountId;
    private String name;
    private double balance;
    private String accountType;

    public BankAccount(int accountId, String name,
                       double balance, String accountType) {

        this.accountId = accountId;
        this.name = name;
        this.balance = balance;
        this.accountType = accountType;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }
}