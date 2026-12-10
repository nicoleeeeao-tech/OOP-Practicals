package activity3;

public class Main {
    public static void main(String[] args) {
        System.out.println(" Creating Accounts ");
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount("ACC101", "Amina Kamau", "Savings", 5000.0); 

        System.out.println("\n Updating Account 1 via Setters ");
        acc1.setAccountNumber("ACC102");
        acc1.setAccountHolder("Brian Ochieng");
        acc1.setAccountType("Current");

        System.out.println("\n Accessing Info via Getters ");
        System.out.println("Account 2 Holder: " + acc2.getAccountHolder());
        System.out.println("Account 2 Initial Balance: " + acc2.getBalance());

        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        System.out.println("\n Valid Transactions ");
        acc1.deposit(3000.0);
        acc2.deposit(1500.0);
        acc2.withdraw(2000.0);

        System.out.println("\n Testing Invalid Transactions & Rules ");
        acc1.deposit(-500.0);        
        acc1.withdraw(0.0);          
        acc1.withdraw(10000.0);      
        acc1.setAccountHolder("");   
        BankAccount badAcc = new BankAccount("", "Test User", "Savings", -100.0); 
        
        System.out.println("\n Final Account Details ");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
}
