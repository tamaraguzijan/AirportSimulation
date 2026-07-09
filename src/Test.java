import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        try {
            ArrayList<Airport> airports = new ArrayList<>();
            ArrayList<Flight> flights = new ArrayList<>();

            CSVHandler handler = new CSVHandler();
            handler.read("test.csv", airports, flights);

            for (Airport a : airports) System.out.println(a.getCode() + " " + a.getName());
            for (Flight f : flights) System.out.println(f.getAirport1().getCode() + " -> " + f.getAirport2().getCode());
            handler.write("output.csv", airports, flights);
        } catch (Exception e) {
            System.out.println("Greska: " + e.getMessage());
        }
    }
}
