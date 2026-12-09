package src.banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        this.accountNumber = "ACC-0000";
        this.accountHolder = "Unassigned";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (initialBalance < 0) {
            System.out.println("Invalid initial balance. Initial balance cannot be negative; setting to 0.00.");
            this.balance = 0.0;
        } else {
            this.balance = initialBalance;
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
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") && !accountType.equalsIgnoreCase("Current"))) {
            System.out.println("Invalid account type '" + accountType + "'. Defaulting to 'Savings'.");
            this.accountType = "Savings";
        } else {
            String normalized = accountType.trim().toLowerCase();
            this.accountType = Character.toUpperCase(normalized.charAt(0)) + normalized.substring(1);
        }
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected for " + accountNumber + ": Amount must be positive.");
            return false;
        }
        balance += amount;
        System.out.printf("Deposited %.2f into %s. Current balance: %.2f%n", amount, accountNumber, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected for " + accountNumber + ": Amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.printf("Withdrawal rejected for %s: Insufficient balance (Available: %.2f, Requested: %.2f).%n",
                    accountNumber, balance, amount);
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrew %.2f from %s. Current balance: %.2f%n", amount, accountNumber, balance);
        return true;
    }

    public void displayAccountDetails() {
        System.out.println("========================================");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Balance        : %.2f%n", balance);
        System.out.println("========================================");
    }
}

