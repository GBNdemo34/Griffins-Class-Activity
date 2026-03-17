import java.util.Scanner;

public class TransportSystem {

    public static void main(String[] args) {

         Scanner input = new Scanner(System.in);

         try {

             System.out.print("Enter route distance (km): ");
             double distance = input.nextDouble();
            Route route = new Route(distance);

             input.nextLine(); // clear buffer

             System.out.print("Enter Bus ID: ");
             String busId = input.nextLine();

             System.out.print("Enter fare rate per km: ");
             double rate = input.nextDouble();

            Bus bus = new Bus(busId, route, rate);

             input.nextLine();

             System.out.print("Enter passenger name: ");
             String name = input.nextLine();

             System.out.print("Enter passenger balance: ");
             double balance = input.nextDouble();

            Passenger passenger = new Passenger(name, balance);

            bus.start();

            double fare = bus.calculateFare();
            System.out.println("Calculated Fare: " + fare);

            passenger.displayRole();
            passenger.pay(fare);

             System.out.print("Enter bus latitude: ");
             double lat = input.nextDouble();

             System.out.print("Enter bus longitude: ");
             double lon = input.nextDouble();

            bus.updateLocation(lat, lon);

            System.out.println("Total Vehicles: " + Vehicle.getTotalVehicles());

        }

         catch (Exception e) {
             System.out.println("Invalid input! Please enter correct data.");
        }

         finally {
             System.out.println("Program execution completed.");
             input.close();
        }
    }
}