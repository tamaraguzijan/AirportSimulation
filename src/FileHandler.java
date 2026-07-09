import java.util.ArrayList;

public abstract class FileHandler {
    public abstract ArrayList<Airport> readAirports(String path) throws Exception;

    public abstract ArrayList<Flight> readFlights(String path) throws Exception;

    public abstract void write(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception;

    public abstract String serializeAirport(Airport a);

    public abstract String serializeFlight(Flight f);

    public abstract Airport parseAirport(String line) throws Exception;

    public abstract Flight parseFlight(String line) throws  Exception;

}

