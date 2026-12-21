package Backend;

import Views.TimerPanel;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Timer;
import javax.swing.JTable;


public class TimerInit implements KeyListener{

    public boolean timerOn = false;
    private TimerPanel panel;
    private static final TableHandler th = new TableHandler();
    private final Timer mainTimer = new Timer(1, e->{

        panel.addTick();

    });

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
            panel.resetTimer();
            panel.readyTimer();
            setTimerGo();
            return;
        }
        System.out.println("peen");
        th.insertRowData(panel.getTime(), "here");
        panel.unreadyTimer();
        stopTimer();
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

        int action = keyEvent.getKeyCode();
        if(action == KeyEvent.VK_SPACE && !timerOn) {
            stopTimer();
            panel.unreadyTimer();
            return;
        }
        panel.unreadyTimer();
        mainTimer.start();

    }

    private void setTimerGo(){

        stopTimer();
        panel.timerGo();
        timerOn = true;

    }

    private void stopTimer(){

        try{
            mainTimer.stop();
            timerOn = false;
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

}
