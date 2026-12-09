package src.banking;

public class main {
    public static void main(String[] args) {
        BankAccount savingsAcc = new BankAccount("ACC-201", "Wanjiku Mwangi", "Savings", 12000.0);
        BankAccount currentAcc = new BankAccount();

        currentAcc.setAccountNumber("ACC-202");
        currentAcc.setAccountHolder("David Kiprop");
        currentAcc.setAccountType("Current");

        System.out.println("Savings Account Holder : " + savingsAcc.getAccountHolder());
        System.out.println("Current Account Type   : " + currentAcc.getAccountType());
        System.out.println("Current Account Balance: " + currentAcc.getBalance());

        savingsAcc.deposit(3000.0);
        currentAcc.deposit(18000.0);
        savingsAcc.deposit(-500.0);
        currentAcc.deposit(0.0);

        savingsAcc.withdraw(4500.0);
        currentAcc.withdraw(5000.0);
        savingsAcc.withdraw(50000.0);
        currentAcc.withdraw(-250.0);

        try {
            BankAccount badAcc = new BankAccount("", "Grace Njeri", "Savings", 500.0);
            badAcc.displayAccountDetails();
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation error caught: " + ex.getMessage());
        }

        savingsAcc.displayAccountDetails();
        currentAcc.displayAccountDetails();
    }
}