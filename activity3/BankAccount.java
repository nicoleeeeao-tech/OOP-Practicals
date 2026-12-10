package activity3;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType; 
    private double balance;

    public BankAccount() {
        this.accountNumber = "ACC000";
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Error: Initial balance cannot be negative. Setting balance to 0.0.");
            this.balance = 0.0;
        }
    }

   public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Error: Account number cannot be empty.");
            if (this.accountNumber == null) this.accountNumber = "INVALID";
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Error: Account holder name cannot be empty.");
            if (this.accountHolder == null) this.accountHolder = "Unknown";
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null && (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Error: Account type must be 'Savings' or 'Current'. Defaulting to 'Savings'.");
            if (this.accountType == null) this.accountType = "Savings";
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit: Amount must be positive.");
        }
    }

        public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal: Amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Invalid withdrawal: Insufficient funds (Available: " + balance + ").");
        } else {
            balance -= amount;
            System.out.println("Withdrew: " + amount + " | New Balance: " + balance);
        }
    }

    public void displayAccountDetails() {
        System.out.println("ACCOUNT DETAILS...:");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
    }
}
