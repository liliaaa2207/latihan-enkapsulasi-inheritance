package bank;

class Account {
    String accNo;
    double balance;

    // Constructor
    Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    // Method umum untuk menampilkan info akun
    void showInfo() {
        System.out.println("Account No: " + accNo + ", Balance: " + balance);
    }
}

// ----------------------------------------
// Subclass: SavingsAccount
// ----------------------------------------
class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(String accNo, double balance, double interestRate) {
        super(accNo, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        balance += balance * interestRate;
        System.out.println("Interest added for " + accNo + ". New balance: " + balance);
    }
}

// ----------------------------------------
// Subclass: CheckingAccount
// ----------------------------------------
class CheckingAccount extends Account {
    double overdraftLimit;

    CheckingAccount(String accNo, double balance, double overdraftLimit) {
        super(accNo, balance);
        this.overdraftLimit = overdraftLimit;
    }
}

// ----------------------------------------
// Class utama
// ----------------------------------------
public class Latihan2 {
    public static void main(String[] args) {
        // Buat array berisi berbagai jenis akun
        Account[] accounts = {
            new SavingsAccount("SA001", 1000.0, 0.05),
            new CheckingAccount("CA001", 2000.0, 500.0),
            new SavingsAccount("SA002", 1500.0, 0.03),
            new CheckingAccount("CA002", 2500.0, 1000.0)
        };

        // Iterasi setiap akun
        for (Account acc : accounts) {
            acc.showInfo();

            // Jika akun adalah SavingsAccount, tambahkan bunga
            if (acc instanceof SavingsAccount) {
                SavingsAccount sa = (SavingsAccount) acc; // lakukan casting
                sa.addInterest();
            }

            System.out.println("----------------------");
        }
    }
}