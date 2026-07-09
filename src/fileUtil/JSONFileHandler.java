package fileUtil;

import com.google.gson.*;
import exceptions.InvalidFileFormat;
import model.Airport;
import model.Flight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class JSONFileHandler extends FileHandler {

    @Override
    public void read(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception {
        Gson gson=new Gson();

        try(BufferedReader br=new BufferedReader(new FileReader(path))){
            JsonObject root= JsonParser.parseReader(br).getAsJsonObject();
            JsonArray airportsArr=root.getAsJsonArray("airports");
            JsonArray flightsArr=root.getAsJsonArray("flights");
            for (JsonElement e:airportsArr){
                JsonObject obj=e.getAsJsonObject();
                if (!obj.has("code") || !obj.has("name") || !obj.has("x") || !obj.has("y"))
                    throw new InvalidFileFormat();
                airports.add(new Airport( obj.get("name").getAsString(), obj.get("code").getAsString(), obj.get("x").getAsInt(),obj.get("y").getAsInt()));
            }
            for (JsonElement e:flightsArr){
                JsonObject obj=e.getAsJsonObject();
                if (!obj.has("from")||!obj.has("to")||!obj.has("departure")|| !obj.has("duration"))
                    throw new InvalidFileFormat();
                Airport from=Airport.getAirport(obj.get("from").getAsString());
                Airport to=Airport.getAirport(obj.get("to").getAsString());
                if (from==null||to==null) throw new InvalidFileFormat();
                flights.add(new Flight(from, to, obj.get("departure").getAsString(),obj.get("duration").getAsInt()));
            }
        }
    }

    @Override
    public void write(String path, ArrayList<Airport> airports, ArrayList<Flight> flights) throws Exception {
        try (PrintWriter pw=new PrintWriter(path)){
            pw.println("{");
            pw.println("\"airports\":[");
            for (int i=0; i<airports.toArray().length; i++){
                pw.print(serializeAirport(airports.get(i)));
                if(i<airports.toArray().length-1) pw.print(",");
                pw.print("\n");
            }
            pw.println("],");
            pw.println("\"flights\":[");
            for (int i=0; i<flights.toArray().length;i++){
                pw.print(serializeFlight(flights.get(i)));
                if (i<flights.toArray().length-1) pw.print(",");
                pw.print("\n");
            }
            pw.print("]\n}");
        }
    }

    @Override
    public String serializeAirport(Airport a) {
        String out="{\"code\":\""+a.getCode()+"\",\"name\":\""+a.getName()+"\",\"x\":"+a.getX()+",\"y\":"+a.getY()+"}";
        return out;
    }

    @Override
    public String serializeFlight(Flight f) {
        String out="{\"from\":\""+f.getAirport1().getCode()+"\",\"to\":\""+f.getAirport2().getCode()+"\",\"departure\":\""+String.format("%02d:%02d",f.getDepartureTime()/60, f.getDepartureTime()%60)+"\",\"duration\":"+f.getFlightDuration()+"}";
        return out;
    }

    @Override
    public Airport parseAirport(String obj) throws Exception {return null;}

    @Override
    public Flight parseFlight(String obj) throws Exception {return null;}
}
