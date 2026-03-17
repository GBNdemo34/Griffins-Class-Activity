public class Bus extends Vehicle {

    private double rate;

    public Bus(String vehicleId, Route route, double rate) {
        super(vehicleId, route);
        this.rate = rate;
    }

    public double calculateFare() {
        return route.getDistance() * rate;

    }
}