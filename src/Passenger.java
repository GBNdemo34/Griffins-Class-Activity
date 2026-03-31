public class Passenger extends Person implements Payable {

    private double walletBalance;

    public String toFileString() {
        return getName() + "," + walletBalance;
    }

    public Passenger(String name, double walletBalance) {
        super(name);
        this.walletBalance = walletBalance;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void addFunds(double amount) {
        this.walletBalance += amount;
    }

    @Override
    public void pay(double amount) {
        if (walletBalance >= amount) {
            walletBalance -= amount;
            System.out.println(getName() + " paid: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void displayRole() {
        System.out.println("Role: Passenger");
    }
}