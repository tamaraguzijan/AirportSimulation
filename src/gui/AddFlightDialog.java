package gui;

import exceptions.IllegalArguments;
import model.Airport;
import model.Flight;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AddFlightDialog extends Dialog{
    public AddFlightDialog(MainFrame owner, ArrayList<Flight> flights, DefaultTableModel tableModel){
        super(owner,"Add Flight", true);
        setSize(300,200);
        setLayout(new GridLayout(5,2));
        TextField fromField=new TextField();
        TextField toField=new TextField();
        TextField departureField=new TextField();
        TextField durationField=new TextField();
        add(new Label("From: "));
        add(fromField);
        add(new Label("To: "));
        add(toField);
        add(new Label("Departure: "));
        add(departureField);
        add(new Label("Duration: "));
        add(durationField);
        Button confirm=new Button("Confirm");
        Button cancel=new Button ("Cancel");
        add(confirm);
        add(cancel);
        confirm.addActionListener(e -> {
            owner.timer.interrupt();
            try{
                try{

                    Airport a1=Airport.getAirport(fromField.getText());
                    Airport a2=Airport.getAirport(toField.getText());
                    if (a1==null||a2==null) throw new IllegalArguments("Invalid airport codes!");
                    Flight f=new Flight(a1,a2,departureField.getText(),Integer.parseInt(durationField.getText()));
                    flights.add(f);
                    tableModel.addRow(new Object[]{f.getAirport1().getCode(),f.getAirport2().getCode(),String.format("%02d:%02d",f.getDepartureTime()/60, f.getDepartureTime()%60),f.getFlightDuration()});
                    dispose();
                }
                catch (NumberFormatException n){
                    throw new IllegalArguments("Duration field must be a number.");
                }
            }
            catch(Exception ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        cancel.addActionListener(e->{
            owner.timer.interrupt();
            dispose();
        });
        setVisible(true);
    }
}
