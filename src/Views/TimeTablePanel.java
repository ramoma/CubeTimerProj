package Views;

import javax.swing.JScrollPane;
import javax.swing.ScrollPaneLayout;

import java.awt.Dimension;

public class TimeTablePanel extends JScrollPane{

    TimeTablePanel(){

        setPreferredSize(new Dimension(360,90));
        setLayout(new ScrollPaneLayout());

    }

}
