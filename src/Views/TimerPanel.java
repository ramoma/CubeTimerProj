package Views;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

public class TimerPanel extends JPanel{

    private static double time = 0.00;
    private static final JPanel TimePanel = new JPanel();
    private static JLabel TimeLabel = new JLabel();

    TimerPanel(){

        setPreferredSize(new Dimension(360,200));
        setLayout(new FlowLayout());

        TimePanel.setPreferredSize(new Dimension(300,200));
        TimePanel.add(TimeLabel);

        TimeLabel.setText(String.format("%.2f", time));
        TimeLabel.setFont(new Font("JetBrains Mono",Font.BOLD, 50));

        add(TimePanel);


    }

}
