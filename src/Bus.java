public class Bus extends Vehicle {

    private String busType;

    public Bus(String vehicleId, int capacity, Route route, String busType) {
        super(vehicleId, capacity, route);
        this.busType = busType;
    }

    public String getBusType() {
        return busType;
    }

    @Override
    public double calculateFare(double distance) {
        if (busType.equalsIgnoreCase("Express")) {
            return distance * 2.0;
        } else {
            return distance * 1.5;
        }
    }
}