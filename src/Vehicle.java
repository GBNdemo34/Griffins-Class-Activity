public abstract class Vehicle implements Trackable {

    private String vehicleId;
    protected Route route;
    private static int totalVehicles = 0;

    private double latitude;
    private double longitude;

    public Vehicle(String vehicleId, Route route) {
        this.vehicleId = vehicleId;
        this.route = route;
        totalVehicles++;
    }

    public static int getTotalVehicles() {
        return totalVehicles;
    }

    public void start() {
        System.out.println("Vehicle " + vehicleId + " has started.");
    }

    public void stop() {
        System.out.println("Vehicle " + vehicleId + " has stopped.");
    }

    public abstract double calculateFare();

    @Override
    public void updateLocation(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public String getCurrentLocation() {
        return "Lat: " + latitude + ", Long: " + longitude;
    }
}