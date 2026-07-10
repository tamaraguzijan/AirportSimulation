package gui;

import exceptions.FileNotFound;
import exceptions.InvalidFileFormat;
import exceptions.SimulationException;
import fileUtil.CSVHandler;
import fileUtil.FileHandler;
import fileUtil.JSONFileHandler;
import model.Airport;
import model.Flight;
import model.Simulation;
import util.InactivityTimer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class MainFrame extends Frame {
    public MainFrame(){
        super("Air Traffic Simulation");
        setSize(900 ,600);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        setLayout(new BorderLayout());
        add(north,BorderLayout.NORTH);
        add(center,BorderLayout.CENTER);
        north.add(createNorthPanel(),"TABLE");
        center.add(createCenterPanel(),"TABLE");
        airportTable.setDefaultEditor(Object.class, null);
        flightTable.setDefaultEditor(Object.class, null);
        airportTable.getTableHeader().setReorderingAllowed(false);
        flightTable.getTableHeader().setReorderingAllowed(false);
        timer=new InactivityTimer(this);
        timer.start();
        mapPanel=new MapPanel(airports, timer);
        simLabel=new Label("00:00");
        north.add(createNorthMap(),"MAP");
        center.add(createCenterMap(),"MAP");
        setVisible(true);
    }
    private Panel createCenterPanel(){
        Panel centerPanel=new Panel();
        centerPanel.setLayout(new GridLayout(1,2));
        Panel airportPanel=new Panel(new BorderLayout());
        Panel flightsPanel=new Panel(new BorderLayout());
        Label a=new Label("Airports", Label.CENTER);
        Label f=new Label("Flights", Label.CENTER);
        airportPanel.add(new JScrollPane(airportTable), BorderLayout.CENTER);
        airportPanel.add(a,BorderLayout.NORTH);
        flightsPanel.add(new JScrollPane(flightTable),BorderLayout.CENTER);
        flightsPanel.add(f, BorderLayout.NORTH);
        centerPanel.add(airportPanel);
        centerPanel.add(flightsPanel);
        return centerPanel;
    }
    private Panel createCenterMap(){
        JScrollPane scroll = new JScrollPane(checkbox);
        scroll.setPreferredSize(new Dimension(250, 400));
        centerMap.add(mapPanel, BorderLayout.CENTER);
        centerMap.add(scroll, BorderLayout.WEST);
        return centerMap;
    }
    private Panel createCheckboxPanel(){
        for (Airport a:airports){
            Checkbox box=new Checkbox(a.getCode()+" - "+a.getName()+"("+a.getX()+","+a.getY()+")",true);
            box.addItemListener(e->{
                timer.interrupt();
                if (e.getStateChange()== ItemEvent.DESELECTED){
                    mapPanel.uncheck(a);
                }
                else mapPanel.check(a);
                mapPanel.repaint();
            });
            checkbox.add(box);
        }


        return checkbox;

    }
    private void refreshCheckboxPanel(){
        checkbox.removeAll();
        createCheckboxPanel();
        checkbox.revalidate();
        checkbox.repaint();
    }
    private Panel createNorthMap(){
        Panel northMap=new Panel();
        Button tableView=new Button("Go To Table");
        Button startSim=new Button("Start Simulation");
        Button stopSim=new Button("Stop Simulation ");
        Button restartSim=new Button("Restart");
        Button pauseSim=new Button("Pause");
        Button resumeSim=new Button("Resume");
        northMap.add(tableView);
        northMap.add(startSim);
        northMap.add(stopSim);
        northMap.add(restartSim);
        northMap.add(pauseSim);
        northMap.add(resumeSim);
        northMap.add(simLabel);
        tableView.addActionListener(e->{
            timer.interrupt();
            northCard.show(north, "TABLE");
            centerCard.show(center,"TABLE");
        });
        startSim.addActionListener(e->{
            timer.interrupt();
            try{
                if (simulation!=null && simulation.isAlive()) throw new SimulationException("Simulation already in progress!");
                simulation=new Simulation(airports,flights,mapPanel,timer,simLabel);
                simulation.start();
            }
            catch (SimulationException se){
                JOptionPane.showMessageDialog(this, se.getMessage(), "Warning", JOptionPane.INFORMATION_MESSAGE);
            }

        });
        stopSim.addActionListener(e->{

            timer.interrupt();
            if (simulation==null) return;
            simulation.stopSimulation();



        });
        restartSim.addActionListener(e->{

            timer.interrupt();
            if (simulation==null) return;
            simulation.stopSimulation();

            simulation=new Simulation(airports,flights,mapPanel,timer,simLabel);
            simulation.start();



        });
        pauseSim.addActionListener(e->{
            timer.interrupt();
            if (simulation!=null) simulation.pause();
        });
        resumeSim.addActionListener(e->{
            if(simulation!=null) simulation.resume();
        });
        return northMap;
    }
    private Panel createNorthPanel(){
        Panel northPanel=new Panel();
        northPanel.setLayout(new GridLayout(2,1));
        Label title=new Label("AIR TRAFFIC SIMULATION", Label.CENTER);
        northPanel.add(title);
        Panel northButtons=new Panel();
        Button addAirport=new Button("Add Airport");
        Button addFlight=new Button("Add Flight");
        Button load=new Button ("Load");
        Button save=new Button("Save");
        Button mapView=new Button("Go To Map");
        northButtons.add(addAirport);
        northButtons.add(addFlight);
        northButtons.add(load);
        northButtons.add(save);
        northButtons.add(mapView);
        northPanel.add(northButtons);
        addAirport.addActionListener(e->{
            timer.interrupt();
            new AddAirportDialog(this, airports,airportModel);

        });
        addFlight.addActionListener(e->{
            timer.interrupt();
            new AddFlightDialog(this, flights, flightModel);
            timer.interrupt();
        });
        load.addActionListener(e->{
            timer.interrupt();
            FileDialog fd=new FileDialog(this, "Load", FileDialog.LOAD);
            fd.setVisible(true);
            if (fd.getFile()==null) return;
            String path=fd.getDirectory()+fd.getFile();

            try{
                FileHandler handler;
                if (path.endsWith("csv")) handler=new CSVHandler();
                else if (path.endsWith("json")) handler=new JSONFileHandler();
                else throw new FileNotFound("Input file must be JSON or CSV!");
                Airport.clearCodes();
                airports.clear();
                flights.clear();
                handler.read(path,airports,flights);
                displayTable();
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
            }

        });
        save.addActionListener(e->{
            timer.interrupt();
            FileDialog fd=new FileDialog(this, "Save", FileDialog.SAVE);
            fd.setVisible(true);
            String path=fd.getDirectory()+fd.getFile();
            if (fd.getFile()==null) return;
            try{
                FileHandler handler;
                if (path.endsWith("csv")) handler=new CSVHandler();
                else if  (path.endsWith("json")) handler=new JSONFileHandler();
                else throw new FileNotFound("Output file must be JSON or CSV!");
                handler.write(path,airports,flights);
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        mapView.addActionListener(e->{
            northCard.show(north, "MAP");
            centerCard.show(center,"MAP");
        });
        return northPanel;
    }
    public void displayTable(){
        airportModel.setRowCount(0);
        flightModel.setRowCount(0);
        for (Airport a:airports){
            airportModel.addRow(new Object[]{a.getCode(),a.getName(),String.valueOf(a.getX()),String.valueOf(a.getY())});
        }
        for (Flight f:flights){
            flightModel.addRow(new Object[]{f.getAirport1().getCode(),f.getAirport2().getCode(),String.format("%02d:%02d",f.getDepartureTime()/60, f.getDepartureTime()%60),f.getFlightDuration()});
        }
        mapPanel.repaint();
        refreshCheckboxPanel();
    }
    public void inactivityWarning(){
        EventQueue.invokeLater(()-> new InactivityDialog(this, "Warning",true));

    }


    private ArrayList<Airport> airports=new ArrayList<>();
    private ArrayList<Flight> flights=new ArrayList<>();
    private DefaultTableModel airportModel = new DefaultTableModel(new String[]{"CODE", "NAME", "X", "Y"}, 0);
    private DefaultTableModel flightModel = new DefaultTableModel(new String[]{"FROM", "TO", "DEPARTURE", "DURATION"}, 0);
    private JTable airportTable = new JTable(airportModel);
    private JTable flightTable = new JTable(flightModel);
    private CardLayout northCard=new CardLayout();
    private CardLayout centerCard=new CardLayout();
    private Panel north=new Panel(northCard);
    private Panel center=new Panel(centerCard);
    private Panel checkbox=new Panel(new GridLayout(0,1));
    InactivityTimer timer;
    Label simLabel;
    MapPanel mapPanel;
    Panel centerMap=new Panel(new BorderLayout());
    Simulation simulation;

}
