package gui;

import model.Airport;

import java.awt.*;
import java.util.ArrayList;

public class MapPanel extends Canvas {
    public MapPanel(ArrayList<Airport> airports){
        this.airports=airports;
    }

    @Override
    public void paint(Graphics g) {
        int width=getWidth();
        int height=getHeight();
        for (Airport a:airports) {
            int x=(a.getX()+180)*width/360;
            int y=(90-a.getY())*height/180;
            g.setColor(Color.GRAY);
            g.fillRect(x-3,y-3,6,6);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.PLAIN, 10));
            g.drawString(a.getCode(), x+7, y+7);
        }
    }
    private ArrayList<Airport> airports;
}
