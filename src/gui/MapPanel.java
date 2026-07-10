package gui;

import model.Airport;
import model.Plane;
import model.Simulation;
import util.InactivityTimer;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashSet;

public class MapPanel extends Canvas {
    public MapPanel(ArrayList<Airport> airports, InactivityTimer timer){
        this.airports=airports;
        this.timerReference=timer;

        Thread blinkRed= new Thread(()->{
            while(true){
                try{
                    Thread.sleep(500);
                    red=!red;
                    if (selectedAirport!=null){
                        timerReference.interrupt();
                        repaint();
                    }

                }
                catch (InterruptedException e){}
            }

        });
        blinkRed.setDaemon(true);
        blinkRed.start();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                timerReference.interrupt();
                Airport a=findClickedAirport(e.getX(),e.getY());
                if (a==null) return;
                if (a==selectedAirport){
                    selectedAirport=null;
                    timerReference.interrupt();
                }
                else {
                    selectedAirport=a;
                }

            }
        });
    }


    @Override
    public void paint(Graphics g) {
        int width=getWidth();
        int height=getHeight();
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, width, height);
        for (Airport a:airports) {
            if (invisible.contains(a)) continue;
            int x=(a.getX()+180)*width/360;
            int y=(90-a.getY())*height/180;
            if (a==selectedAirport && red) g.setColor(Color.RED);
            else g.setColor(Color.GRAY);
            g.fillRect(x-3,y-3,6,6);
            g.setColor(Color.BLACK);
            //g.setFont(new Font("Arial", Font.BOLD, 11));
            g.drawString(a.getCode(), x+7, y+7);
        }
        for (Plane p:activePlanes){
            if (!p.isActive()) return;
            if (invisible.contains(p.getFlight().getAirport1())||invisible.contains(p.getFlight().getAirport2())) return;
            int px = (int)(((p.getFromX() + (p.getToX() - p.getFromX()) * p.getProgress()) + 180) * width / 360.0);
            int py = (int)((90 - (p.getFromY() + (p.getToY() - p.getFromY()) * p.getProgress())) * height / 180.0);
            g.setColor(Color.BLUE);
            g.fillOval(px-3,py-3,6,6);
        }

    }
    @Override
    public void update(Graphics g) {
        Image buffer = createImage(getWidth(), getHeight());
        Graphics bg = buffer.getGraphics();
        paint(bg);
        g.drawImage(buffer, 0, 0, this);
    }
    public Airport findClickedAirport(int mx, int my){
        int width=getWidth();
        int height=getHeight();
        for (Airport a:airports) {
            if (invisible.contains(a)) continue;
            int x = (a.getX() + 180) * width / 360;
            int y = (90 - a.getY()) * height / 180;
            if (mx>=x-3 && mx<=x+3 && my>=y-3 && my<=y+3 ) return a;
        }
        return null;
    }

    public ArrayList<Plane> getActivePlanes() {return activePlanes;}
    public void setActivePlanes(ArrayList<Plane> activePlanes) {this.activePlanes = activePlanes;}
    private ArrayList<Plane> activePlanes = new ArrayList<>();
    private volatile boolean red=false;
    public void check(Airport a){invisible.remove(a);}
    public void uncheck(Airport a){invisible.add(a);}
    private ArrayList<Airport> airports;
    private HashSet<Airport> invisible=new HashSet<>();
    private Airport selectedAirport=null;
    private InactivityTimer timerReference;
}
