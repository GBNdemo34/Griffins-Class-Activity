public class TransportSystem {

    public static void main(String[] args) {

        Route route1 = new Route("R1", "CBD", "Westlands", 10);

        Bus bus1 = new Bus("B101", 50, route1, "Express");

        Passenger passenger1 = new Passenger("P01", "John", 100);

        bus1.start();

        double fare = bus1.calculateFare(route1.getDistance());
        System.out.println("Fare: " + fare);

        passenger1.displayRole();
        passenger1.pay(fare);

        bus1.updateLocation(-1.286389, 36.817223);
        System.out.println("Bus Location: " + bus1.getCurrentLocation());

        bus1.stop();

        System.out.println("Total Vehicles: " + Vehicle.getTotalVehicles());
    }
}