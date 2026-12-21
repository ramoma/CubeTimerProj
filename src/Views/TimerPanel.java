package Views;

import Backend.TimerInit;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.Font;

public class TimerPanel extends JPanel{

    private static int timeMilliseconds = 0;
    private static int timeMinutes = 0;
    private static int timeHours = 0;
    private static final JPanel TimePanel = new JPanel();
    private static JLabel TimeLabel = new JLabel();
    private static TimerInit timerInit;
    TimerPanel(){

        setPreferredSize(new Dimension(360,200));
        setLayout(new FlowLayout());
        setFocusable(true);
        timerInit = new TimerInit(this);
        addKeyListener(timerInit);

        TimePanel.setPreferredSize(new Dimension(300,200));
        TimePanel.add(TimeLabel);

        TimeLabel.setText("0:0:0");
        TimeLabel.setFont(new Font("JetBrains Mono",Font.BOLD, 50));

        add(TimePanel);

    }

    public void readyTimer(){ TimeLabel.setForeground(Color.RED); }
    public void timerGo(){ TimeLabel.setForeground(Color.GREEN); }
    public void unreadyTimer(){ TimeLabel.setForeground(Color.BLACK); }

    public void addTick(){
        timeMilliseconds += 1;
        if(timeMilliseconds == 999) { timeMinutes++; timeMilliseconds = 0;}
        if(timeMinutes == 60) {timeHours++; timeMinutes = 0;}
        TimeLabel.setText(String.format("%d:%d.%d",timeHours, timeMinutes, timeMilliseconds));
    }

    public String getTime(){

        return TimeLabel.getText();

    }

    public void resetTimer(){

        TimeLabel.setText("0:0:0");
        timeMilliseconds = 0;
        timeMinutes = 0;
        timeHours = 0;
    }

}
