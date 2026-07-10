package util;

import gui.MainFrame;

public class InactivityTimer extends Thread{
    public InactivityTimer (MainFrame frame){
        this.mainFrame=frame;
        this.setDaemon(true);
    }
    public void pause(){
        paused=true;
    }
    public void resume(){
        paused=false;
        interrupt();
    }
    @Override
    public void run(){
        while(true){
            try{
                Thread.sleep(60000);
                if (!paused) mainFrame.inactivityWarning();
            }
            catch (InterruptedException e){

            }
        }

    }
    private MainFrame mainFrame;
    private volatile boolean paused=false;
}
