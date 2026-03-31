import java.io.*;
import java.util.ArrayList;

class FileHandler {

    // Save passengers to file
    public static void savePassengers(ArrayList<Passenger> passengers) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("passengers.txt"))) {

            for (Passenger p : passengers) {
                writer.write(p.toFileString());
                writer.newLine();
            }

            System.out.println("Passengers saved to file.");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    // Load passengers from file
    public static ArrayList<Passenger> loadPassengers() {

        ArrayList<Passenger> passengers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("passengers.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                double balance = Double.parseDouble(data[1]);

                passengers.add(new Passenger(name, balance));
            }

            System.out.println("Passengers loaded from file.");

        } catch (IOException e) {
            System.out.println("No file found, starting fresh.");
        }

        return passengers;
    }
}