class BankAccount {
    String ownerName;
    
    double balance; 
    
    static double interestRate = 0.05;
    
    static int countAccount = 0;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        countAccount++;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public static void updateInterestRate(double newRate) {
        interestRate = newRate;
    }
}

public class MainBank {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Alice");
        BankAccount acc2 = new BankAccount("Bob");

        System.out.println("--- THẢM HỌA 1: SAI LỆCH TRẠNG THÁI ---");
        acc1.deposit(1000);
        System.out.println("Tài khoản Alice: " + acc1.ownerName + " | Số dư: " + acc1.balance);
        
        acc2.deposit(500);
        System.out.println("Tài khoản Alice sau khi Bob nạp tiền: " + acc1.balance);
        System.out.println("Tài khoản Bob: " + acc2.ownerName + " | Số dư: " + acc2.balance);

        System.out.println("\n--- THẢM HỌA 2: LÃNG PHÍ BỘ NHỚ ---");
        BankAccount acc3 = new BankAccount("Charlie");
        BankAccount.updateInterestRate(0.06);
        System.out.println("Lãi suất tài khoản Alice: " + acc1.interestRate);
        System.out.println("Lãi suất tài khoản Bob: " + acc2.interestRate);

        BankAccount.updateInterestRate(0.07);
        System.out.println("Lãi suất tài khoản Alice: " + acc1.interestRate);
        System.out.println("Lãi suất tài khoản Bob: " + acc2.interestRate);
    }
}