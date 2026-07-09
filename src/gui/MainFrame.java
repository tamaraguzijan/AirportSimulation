package gui;

import model.Airport;
import model.Flight;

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
        this.add(createCenterPanel(), BorderLayout.CENTER);
        this.add(createNorthPanel(), BorderLayout.NORTH);
        this.add(createSouthPanel(),BorderLayout.SOUTH);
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
            new AddAirportDialog(this, airports,airportModel,status);
        });
        return northPanel;
    }
    private Panel createSouthPanel(){
        Panel southPanel=new Panel();
        southPanel.add(status);
        status.setForeground(Color.RED);
        return southPanel;
    }
    private Label status=new Label("",Label.LEFT);
    private ArrayList<Airport> airports=new ArrayList<>();
    private ArrayList<Flight> flights=new ArrayList<>();
    private DefaultTableModel airportModel = new DefaultTableModel(new String[]{"CODE", "NAME", "X", "Y"}, 0);
    private DefaultTableModel flightModel = new DefaultTableModel(new String[]{"FROM", "TO", "DEPARTURE", "DURATION"}, 0);
    private JTable airportTable = new JTable(airportModel);
    private JTable flightTable = new JTable(flightModel);

}
