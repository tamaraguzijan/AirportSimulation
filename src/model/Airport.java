package model;

import exceptions.IllegalArguments;

import java.lang.reflect.Array;
import java.util.*;


public class Airport {
    public Airport(String name, String code, int coordinateX, int coordinateY) throws IllegalArguments{
        validateAirport(name, code, coordinateX, coordinateY);
        this.name = name;
        this.code = code;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        codes.put(code,this);
    }

    public String getName() {
        return name;
    }
    public String getCode() {
        return code;
    }

    public int getX() {
        return coordinateX;
    }

    public int getY() {
        return coordinateY;
    }

    @Override
    public boolean equals(Object other) {
        if (other==null) return false;
        if (this==other) return true;
        if (!(other instanceof Airport)) return false;
        Airport airport=(Airport) other;
        return Integer.compare(coordinateX, airport.coordinateX) == 0 && Integer.compare(coordinateY, airport.coordinateY) == 0 && (name.equals(airport.name)) && (code.equals(airport.code));
    }
    static public Airport getAirport(String code){
        return codes.get(code);
    }
    static public void clearCodes() {
        codes.clear();
    }

    static public void validateAirport(String name, String code, int X, int Y) throws IllegalArguments{
        if (!code.matches("[A-Z]{3}")) throw new IllegalArguments("Airport code has to be 3 capital letters");
        if (codes.containsKey(code)) throw new IllegalArguments("Airport has to be unique");
        if (X<-180||X>180) throw new IllegalArguments("X has to be in [-180,180]");
        if (Y<-90||Y>90) throw new IllegalArguments("Y has to be in [-90,90]");
    }
    public void setLastDepartureTime(int simTime){lastDepartureTime=simTime;}
    public boolean checkDeparture(int simTime){return simTime-lastDepartureTime>=10 && peakQueue().getDepartureTime()>=simTime;}
    public void pushToQueue(Flight f){waitingQueue.add(f);}
    public Flight popFromQueue(){return waitingQueue.poll();}
    public void clearQueue(){waitingQueue.clear(); lastDepartureTime=-10;}
    public Flight peakQueue(){return waitingQueue.peek();}
    public boolean hasWaitingPlanes(){return !waitingQueue.isEmpty();}
    private int lastDepartureTime=-10;
    private Queue<Flight> waitingQueue = new PriorityQueue<>(Comparator.comparingInt(Flight::getDepartureTime));
    static private HashMap<String,Airport> codes=new HashMap<>();
    private String name;
    private String code;
    private int coordinateX;
    private int coordinateY;
}
