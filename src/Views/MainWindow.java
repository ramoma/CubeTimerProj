package Views;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

public class MainWindow extends JFrame{

    private static final JPanel TopPanel = new JPanel();
    private static final JLabel TitleLabel = new JLabel();

    public MainWindow(){

        setTitle("Title");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        TopPanel.setPreferredSize(new Dimension(0, 30));
        TopPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        TopPanel.add(TitleLabel);

        TitleLabel.setText("Cube Timer");

        add(TopPanel);
    }


}
