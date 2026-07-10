package model;

import exceptions.IllegalArguments;

public class Flight {
    public Flight(Airport airport1, Airport airport2, String departure, int flightDuration) throws IllegalArguments {
        validateFlights(airport1,airport2, departure, flightDuration );
        this.airport1 = airport1;
        this.airport2 = airport2;
        this.flightDuration = flightDuration;
        String[] parse=departure.split(":");
        int h=Integer.parseInt(parse[0]);
        int m=Integer.parseInt(parse[1]);
        this.deprtureTime = h*60+m;
    }

    public Airport getAirport1() {
        return airport1;
    }

    public Airport getAirport2() {
        return airport2;
    }

    public int getFlightDuration() {
        return flightDuration;
    }

    public int getDepartureTime() {
        return deprtureTime;
    }

    static private void validateFlights(Airport airport1, Airport airport2, String departure, int flightDuration) throws IllegalArguments {
        if (airport1.equals(airport2))
            throw new IllegalArguments("The flight needs to be between two different airports.");
        if (flightDuration <= 0)
            throw new IllegalArguments("The flight duration must be valid.");
        String[] parse = departure.split(":");
        if (parse.length!=2) throw new IllegalArguments("Departure time must be in hh:mm format!");
        int h = Integer.parseInt(parse[0]);
        int m = Integer.parseInt(parse[1]);
        if (h>23||m>59) throw new IllegalArguments("Invalid departure time!");
    }

    private Airport airport1;
    private Airport airport2;
    private int flightDuration; //in minutes
    private int deprtureTime;
}
