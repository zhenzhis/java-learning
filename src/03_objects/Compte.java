public class Compte {
    private double balance;

    public Compte() {
        balance = 0;
    }

    public Compte(double initialBalance) {
        balance = initialBalance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        balance = balance - amount;
    }

    public double getBalance() {
        return balance;
    }

    public void printInfo() {
        System.out.println("Solde du compte : " + balance + " €");
    }
}
