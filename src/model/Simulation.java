package model;

import gui.MapPanel;
import util.InactivityTimer;

import java.awt.*;
import java.util.ArrayList;

public class Simulation extends Thread{
    public Simulation( ArrayList<Airport> airports, ArrayList<Flight> flights, MapPanel map, InactivityTimer timer, Label simLabel){
        this.airports=airports;
        this.flights=flights;
        this.mapPanel=map;
        this.myTimer=timer;
        this.label=simLabel;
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
                while (paused) Thread.sleep(100);
                boolean end=true;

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
                Thread.sleep(100);
                simulationTime++;
                label.setText(formatSimTime(simulationTime));
                Thread.sleep(100);
                simulationTime++;
                label.setText(formatSimTime(simulationTime));
                mapPanel.setActivePlanes(activePlanes);
                mapPanel.repaint();
                if (end&&activePlanes.isEmpty()) break;

            }
            catch (InterruptedException i){}
        }

    }
    private String formatSimTime(int time){
        if (time>=24*60){
            time%=24*60;
        }
        return String.format("%02d:%02d",time/60, time%60);
    }
    public void stopSimulation() {
        this.interrupt();
        activePlanes.clear();
        mapPanel.setActivePlanes(activePlanes);
        mapPanel.repaint();
        for (Airport a:airports) a.clearQueue();
    }
    public void pause(){paused=true;}
    public void resume(){paused=false;}
    private volatile boolean paused=false;
    ArrayList<Plane> activePlanes=new ArrayList<>();
    ArrayList<Airport> airports;
    ArrayList<Flight> flights;
    MapPanel mapPanel;
    private int simulationTime=0;
    private Label label;
    private InactivityTimer myTimer;

}
