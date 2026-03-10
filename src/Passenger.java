public class Passenger extends Person implements Payable {

    private double walletBalance;

    public Passenger(String id, String name, double walletBalance) {
        super(id, name);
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

    @Override
    public void displayRole() {
        System.out.println("Role: Passenger");
    }
}