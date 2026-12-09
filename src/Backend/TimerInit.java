package Backend;

import Views.TimerPanel;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Timer;


public class TimerInit implements KeyListener{

    public boolean timerOn = false;
    private TimerPanel panel = null;
    private Timer timer;

    public TimerInit(TimerPanel panel){

        this.panel = panel;

    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {

        int action = keyEvent.getKeyCode();
        if(action == KeyEvent.VK_SPACE && !timerOn) {
            panel.readyTimer();
            timer = new Timer(5000, e -> setTimerGo());
            timer.setRepeats(false);
            timer.start();
        } else {

            panel.unreadyTimer();

        }

    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

        int action = keyEvent.getKeyCode();
        if(action == KeyEvent.VK_SPACE && !timerOn) {
            stopTimer();
            panel.unreadyTimer();
            return;
        }
        stopTimer();
        panel.unreadyTimer();


    }

    private void setTimerGo(){

        System.out.println("timer went off");
        stopTimer();
        panel.timerGo();
        panel.addTick();
        timerOn = true;

    }

    private void stopTimer(){

        try{
            timer.stop();
            timerOn = false;
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
