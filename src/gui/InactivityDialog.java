package gui;

import util.InactivityTimer;

import java.awt.*;

public class InactivityDialog extends Dialog {

    public InactivityDialog(MainFrame owner, String title, boolean modal) {
        super(owner, title, modal);
        setLayout(new BorderLayout());
        setSize(250,100);
        Label countdownMessage=new Label("Program closes in: 5", Label.CENTER);
        Button stay=new Button("Stay");
        add(countdownMessage, BorderLayout.CENTER);
        add(stay, BorderLayout.SOUTH);
        Thread countdown=new Thread(()->{
            for (int i=5; i>0; i--){
                final int sec=i;
                countdownMessage.setText("Program closes in: "+sec);
                try{
                    Thread.sleep(1000);
                }
                catch (InterruptedException e){
                    return;
                }
            }
            owner.dispose();
        });

        stay.addActionListener(e->{
            countdown.interrupt();
            owner.timer.interrupt();
            dispose();
        });
        countdown.setDaemon(true);
        countdown.start();
        setVisible(true);

    }

}
