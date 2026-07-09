package fileUtil;

import exceptions.InvalidFileFormat;
import model.Airport;
import model.Flight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class CSVHandler extends FileHandler {


    @Override
    public void read(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception {
        try(BufferedReader br=new BufferedReader(new FileReader(path))){
            String line;
            boolean readAirports=false;
            boolean readFlights=false;
            while ((line=br.readLine())!=null){
                if (line.isBlank()) continue;
                if (line.equals("# AIRPORTS")) {
                    readAirports=true;
                    continue;
                }
                if (line.equals("# FLIGHTS")){
                    readAirports=false;
                    readFlights=true;
                    continue;
                }
                if (line.startsWith("CODE")||line.startsWith("FROM")) continue;
                if (readAirports) airports.add(parseAirport(line));
                if (readFlights) flights.add(parseFlight(line));
            }
        }
    }

    @Override
    public void write(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception {
        try (PrintWriter pw=new PrintWriter(path)){
            pw.println("# AIRPORTS");
            pw.println("CODE,NAME,X,Y");
            for (Airport a:airports) pw.println(serializeAirport(a));
            pw.println("# FLIGHTS");
            pw.println("FROM,TO,DEPARTURE,DURATION");
            for (Flight f:flights) pw.println(serializeFlight(f));
        }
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
        return new Airport(args[1],args[0],Integer.parseInt(args[2]), Integer.parseInt(args[3]));
    }

    @Override
    public Flight parseFlight(String line) throws  Exception{
        String[] args=line.split(",");
        if (args.length!=4) throw new InvalidFileFormat();
        Airport from=Airport.getAirport(args[0]);
        Airport to=Airport.getAirport(args[1]);
        if (from==null||to==null) throw new InvalidFileFormat();
        return new Flight(from,to,args[2],Integer.parseInt(args[3]));

    }

}
