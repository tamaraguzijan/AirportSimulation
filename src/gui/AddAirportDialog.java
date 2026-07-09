package gui;

import exceptions.IllegalArguments;
import model.Airport;
import org.w3c.dom.Text;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AddAirportDialog extends Dialog {

    public AddAirportDialog(Frame owner, ArrayList<Airport> airports, DefaultTableModel tableModel, Label status) {
        super(owner,"Add Airport", true);
        setSize(300,200);
        setLayout(new GridLayout(5,2));
        TextField codeField=new TextField();
        TextField nameField=new TextField();
        TextField X=new TextField();
        TextField Y=new TextField();
        add(new Label("Code: "));
        add(codeField);
        add(new Label("Name: "));
        add(nameField);
        add(new Label("X coordinate:"));
        add(X);
        add(new Label("Y coordinate: "));
        add(Y);
        Button confirm=new Button("Confirm");
        Button cancel=new Button ("Cancel");
        add(confirm);
        add(cancel);
        confirm.addActionListener(e -> {
            status.setText("");
            try{
                try{
                    Airport a=new Airport(nameField.getText(),codeField.getText(),Integer.parseInt(X.getText()),Integer.parseInt(Y.getText()));
                    airports.add(a);
                    tableModel.addRow(new Object[]{a.getCode(),a.getName(),String.valueOf(a.getX()),String.valueOf(a.getY())});
                    dispose();
                }
                catch (NumberFormatException n){
                    throw new IllegalArguments("Value of X and Y must be a number.");
                }
            }
            catch(Exception ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                /*
                status.setText(ex.getMessage());*/
            }
        });
        cancel.addActionListener(e->dispose());
        setVisible(true);
    }

}
