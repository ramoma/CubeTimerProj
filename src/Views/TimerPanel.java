package Views;

import Backend.TimerInit;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.Font;

public class TimerPanel extends JPanel{

    private static double time = 0.00;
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

        TimeLabel.setText(String.format("%.2f", time));
        TimeLabel.setFont(new Font("JetBrains Mono",Font.BOLD, 50));

        add(TimePanel);

    }

    public void readyTimer(){ TimeLabel.setForeground(Color.RED); }
    public void timerGo(){ TimeLabel.setForeground(Color.GREEN); }
    public void unreadyTimer(){ TimeLabel.setForeground(Color.BLACK); }

    public void addTick(){ time += 0.01; TimeLabel.setText(String.format("%.2f",time));}

}
