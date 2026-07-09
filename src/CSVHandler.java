import exceptions.IllegalArguments;
import exceptions.InvalidFileFormat;

import java.util.ArrayList;

public class CSVHandler extends FileHandler {

    @Override
    public ArrayList<Airport> readAirports(String path) throws Exception {
        return null;
    }

    @Override
    public ArrayList<Flight> readFlights(String path) throws Exception {
        return null;
    }

    @Override
    public void write(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception {

    }

    @Override
    public String serializeAirport(Airport a) {
        return a.getCode()+","+a.getName()+","+a.getX()+","+a.getY();
    }

    @Override
    public String serializeFlight(Flight f) {
        return f.getAirport1().getCode()+","+f.getAirport2().getCode()+","+String.format("%02d:%02d",f.getDepartureTime()/60,f.getDepartureTime()%60)+","+f.getFlightDuration();
    }

    @Override
    public Airport parseAirport(String line) throws Exception{
        String[] args= line.split(",");
        if (args.length!=4) throw new InvalidFileFormat();
        return new Airport(args[1],args[0],Double.parseDouble(args[2]), Double.parseDouble(args[3]));
    }

    @Override
    public Flight parseFlight(String line) throws  Exception{
        String[] args=line.split(",");

    }

}
