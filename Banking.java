package Lab06;

class Account {
    double balance;
}

class SavingsAccount extends Account {
    // inherits balance from Account
}

class PremiumSavings extends SavingsAccount {

    public void calculateInterest() {
        int interest = (int) (balance * 0.07);
        System.out.println("Interest is " + interest);
    }
}

public class Banking {
    public static void main(String[] args) {
        PremiumSavings ps = new PremiumSavings();
        ps.balance = 100000;
        ps.calculateInterest();
    }
}
