package fileUtil;

import model.Airport;
import model.Flight;

import java.util.ArrayList;

public abstract class FileHandler {
    public abstract void read(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception;
    public abstract void write(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception;

    public abstract String serializeAirport(Airport a);

    public abstract String serializeFlight(Flight f);

    public abstract Airport parseAirport(String o) throws Exception;

    public abstract Flight parseFlight(String o) throws  Exception;

}

