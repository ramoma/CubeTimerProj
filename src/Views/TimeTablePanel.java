package Views;

import javax.swing.JPanel;

import java.awt.Dimension;
import java.awt.FlowLayout;

public class TimeTablePanel extends JPanel {

    private static final JPanel TablePanel = new JPanel();

    TimeTablePanel(){

        setPreferredSize(new Dimension(360,90));
        setLayout(new FlowLayout());

    }

}
