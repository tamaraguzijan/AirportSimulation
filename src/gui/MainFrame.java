package gui;

import exceptions.FileNotFound;
import exceptions.InvalidFileFormat;
import fileUtil.CSVHandler;
import fileUtil.FileHandler;
import fileUtil.JSONFileHandler;
import model.Airport;
import model.Flight;
import util.InactivityTimer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class MainFrame extends Frame {
    public MainFrame(){
        super("Air Traffic Simulation");
        this.setSize(900 ,600);
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        this.setLayout(new BorderLayout());
        //this.add(north,BorderLayout.N)
        this.add(createCenterPanel(), BorderLayout.CENTER);
        this.add(createNorthPanel(), BorderLayout.NORTH);
        airportTable.setDefaultEditor(Object.class, null);
        flightTable.setDefaultEditor(Object.class, null);
        airportTable.getTableHeader().setReorderingAllowed(false);
        flightTable.getTableHeader().setReorderingAllowed(false);
        timer=new InactivityTimer(this);
        timer.start();
        //this.add(createSouthPanel(),BorderLayout.SOUTH);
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
        northButtons.add(addAirport);
        northButtons.add(addFlight);
        northButtons.add(load);
        northButtons.add(save);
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
            String path=fd.getDirectory()+fd.getFile();
            if (fd.getFile()==null) return;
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
        return northPanel;
    }
    private void displayTable(){
        airportModel.setRowCount(0);
        flightModel.setRowCount(0);
        for (Airport a:airports){
            airportModel.addRow(new Object[]{a.getCode(),a.getName(),String.valueOf(a.getX()),String.valueOf(a.getY())});
        }
        for (Flight f:flights){
            flightModel.addRow(new Object[]{f.getAirport1().getCode(),f.getAirport2().getCode(),String.format("%02d:%02d",f.getDepartureTime()/60, f.getDepartureTime()%60),f.getFlightDuration()});
        }
    }
    public void inactivityWarning(){
        new InactivityDialog(this, "Warning",true);
    }
    /*private Panel createSouthPanel(){
        Panel southPanel=new Panel();
        southPanel.add(status);
        status.setForeground(Color.RED);
        return southPanel;
    }*/
    //private Label status=new Label("",Label.LEFT);
    private CardLayout northCard=new CardLayout();
    private CardLayout centerCard=new CardLayout();
    private Panel north=new Panel(northCard);
    private Panel center=new Panel(centerCard);
    //private Panel Map
    private ArrayList<Airport> airports=new ArrayList<>();
    private ArrayList<Flight> flights=new ArrayList<>();
    private DefaultTableModel airportModel = new DefaultTableModel(new String[]{"CODE", "NAME", "X", "Y"}, 0);
    private DefaultTableModel flightModel = new DefaultTableModel(new String[]{"FROM", "TO", "DEPARTURE", "DURATION"}, 0);
    private JTable airportTable = new JTable(airportModel);
    private JTable flightTable = new JTable(flightModel);
    InactivityTimer timer;
}
