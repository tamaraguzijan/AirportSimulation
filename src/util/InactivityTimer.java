package util;

import gui.MainFrame;

public class InactivityTimer extends Thread{
    public InactivityTimer (MainFrame frame){
        this.mainFrame=frame;
        this.setDaemon(true);
    }
    @Override
    public void run(){
        while(true){
            try{
                Thread.sleep(60000);
                mainFrame.inactivityWarning();
            }
            catch (InterruptedException e){

            }
        }

    }
    private MainFrame mainFrame;
}
