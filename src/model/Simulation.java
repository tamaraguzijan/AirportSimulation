package model;

import gui.MapPanel;
import util.InactivityTimer;

import java.util.ArrayList;

public class Simulation extends Thread{
    public Simulation( ArrayList<Airport> airports, ArrayList<Flight> flights, MapPanel map, InactivityTimer timer){
        this.airports=airports;
        this.flights=flights;
        this.mapPanel=map;
        this.myTimer=timer;
        setDaemon(true);
    }
    public void initSimulation(){
        for (Airport a:airports) a.clearQueue();
        for (Flight f: flights) f.getAirport1().pushToQueue(f);
    }
    @Override
    public void run(){
        initSimulation();
        while(true){
            try{
                boolean end=true;
                Thread.sleep(200);
                myTimer.interrupt();
                for (Airport a:airports){
                    if (a.hasWaitingPlanes()) end=false;
                    if (a.hasWaitingPlanes()&&a.checkDeparture(simulationTime)) {
                        a.setLastDepartureTime(simulationTime);
                        Plane plane=new Plane(a.popFromQueue());
                        plane.setActive();
                        activePlanes.add(plane);
                    }
                }
                for (Plane p:activePlanes)p.updateProgress();
                activePlanes.removeIf(f-> f.getProgress() >= 1.0);
                simulationTime+=2;
                mapPanel.setActivePlanes(activePlanes);
                mapPanel.repaint();
                if (end&&activePlanes.isEmpty()) break;

            }
            catch (InterruptedException i){}
        }

    }
    public void stopSimulation() {
        this.interrupt();
        activePlanes.clear();
        mapPanel.setActivePlanes(activePlanes);
        mapPanel.repaint();
        for (Airport a:airports) a.clearQueue();
    }

    ArrayList<Plane> activePlanes=new ArrayList<>();
    ArrayList<Airport> airports;
    ArrayList<Flight> flights;
    MapPanel mapPanel;
    private int simulationTime=0;
    private InactivityTimer myTimer;

}
