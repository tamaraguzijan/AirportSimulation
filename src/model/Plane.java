package model;

public class Plane {
    public Plane(Flight f){this.flight=f;}

    public int getFromX(){return flight.getAirport1().getX();}
    public int getFromY(){return flight.getAirport1().getY();}
    public int getToX(){return flight.getAirport2().getX();}
    public int getToY(){return flight.getAirport2().getY();}
    public void setActive(){ active=true;}
    public boolean isActive(){return active;}
    void updateProgress(){ progress+=2.0/ flight.getFlightDuration();}
    public Flight getFlight() {return flight;}
    public double getProgress() {return progress;}


    private Flight flight;
    private double progress=0;
    private boolean active=false;
}
