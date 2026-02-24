// -------- INTERFACES --------
interface Trackable {
    void updateLocation(double lat, double lon);
}

interface Payable {
    void pay(double amount);
}

// -------- ABSTRACT CLASS 1 --------
abstract class Person {
    private String name;

    public Person(String name) {
        this.name = name;   // use of this
    }

    public String getName() {
        return name;
    }

    public abstract void role();
}

// -------- ABSTRACT CLASS 2 --------
abstract class Vehicle implements Trackable {
    private String id;
    protected Route route;
    private static int count = 0;

    public Vehicle(String id, Route route) {
        this.id = id;
        this.route = route;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public void start() {
        System.out.println(id + " started");
    }

    public abstract double fare();

    @Override
    public void updateLocation(double lat, double lon) {
        System.out.println("Location: " + lat + ", " + lon);
    }
}

// -------- CONCRETE CLASS 1 --------
class Route {
    private double distance;

    public Route(double distance) {
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }
}

// -------- CONCRETE CLASS 2 --------
class Bus extends Vehicle {
    private double rate;

    public Bus(String id, Route route, double rate) {
        super(id, route);   // use of super
        this.rate = rate;
    }

    @Override
    public double fare() {
        return route.getDistance() * rate;   // method overriding
    }
}

// -------- CONCRETE CLASS 3 --------
class Passenger extends Person implements Payable {
    private double balance;

    public Passenger(String name, double balance) {
        super(name);   // use of super
        this.balance = balance;
    }

    @Override
    public void pay(double amount) {
        balance -= amount;
        System.out.println(getName() + " paid " + amount);
    }

    @Override
    public void role() {
        System.out.println("Role: Passenger");
    }
}

// -------- MAIN CLASS --------
public class TransportSystem {
    public static void main(String[] args) {

        Route r = new Route(10);
        Bus b = new Bus("B1", r, 2);
        Passenger p = new Passenger("Mkisii", 100);

        b.start();
        double fare = b.fare();
        System.out.println("Fare: " + fare);

        p.role();
        p.pay(fare);

        b.updateLocation(-1.28, 36.82);

        System.out.println("Total Vehicles: " + Vehicle.getCount());
    }
}
