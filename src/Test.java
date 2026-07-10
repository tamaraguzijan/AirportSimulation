import fileUtil.JSONFileHandler;
import gui.MainFrame;
import model.Airport;
import model.Flight;

import java.util.ArrayList;

public class Test {
    static void main(String[] args) {
        MainFrame frame = new MainFrame();
    }
}


    /*
    public static void main(String[] args) {
        try {
            ArrayList<Airport> airports = new ArrayList<>();
            ArrayList<Flight> flights = new ArrayList<>();

            JSONFileHandler handler = new JSONFileHandler();
            handler.read("test.json", airports, flights);

            System.out.println("=== AIRPORTS (" + airports.size() + ") ===");
            for (Airport a : airports)
                System.out.println(a.getCode() + " | " + a.getName() + " | " + a.getX() + " | " + a.getY());

            System.out.println("=== FLIGHTS (" + flights.size() + ") ===");
            for (Flight f : flights)
                System.out.println(f.getAirport1().getCode() + " -> " + f.getAirport2().getCode() + " | " + f.getDepartureTime() + " | " + f.getFlightDuration() + "min");



            handler.write("output.json", airports, flights);
            Airport.clearCodes();
            airports.clear();
            flights.clear();
            handler.read("output.json", airports, flights);
            System.out.println("=== NAKON WRITE+READ (" + airports.size() + " airports, " + flights.size() + " flights) ===");

        } catch (Exception e) {
            System.out.println("Greska: " + e.getMessage());
           // e.printStackTrace();
        }
    }*/

