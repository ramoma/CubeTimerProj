package Views;

import Backend.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainWindow extends JFrame{

    private static final JPanel TopPanel = new JPanel();
    private static final JPanel SidePanel = new JPanel();
    private static final JPanel ContentPanel = new JPanel();
    private static final JLabel TitleLabel = new JLabel();
    private static final ScramblePanel scramblePanel = new ScramblePanel();
    private static final JTextField ScrambleLengthInput = new JTextField();
    private static ScrambleCreator sc = new ScrambleCreator();
    private static final JButton GenerateScramebleBtn = new JButton();
    private static final TimerPanel timerPanel = new TimerPanel();
    private static final TableHandler th = new TableHandler();
    private static final AverageTimePanel AVGPanel = new AverageTimePanel();

    public MainWindow(){

        setTitle("Title");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
        checkLengthEmpty();

        TopPanel.setPreferredSize(new Dimension(0, 30));
        TopPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        TopPanel.add(TitleLabel);

        TitleLabel.setText("Cube Timer");

        SidePanel.setPreferredSize(new Dimension(130, 0));
//        SidePanel.setBackground(Color.BLUE);
        SidePanel.setLayout(new FlowLayout());
//        SidePanel.add(ScrambleLengthInput);
        SidePanel.add(GenerateScramebleBtn);

        ScrambleLengthInput.setPreferredSize(new Dimension(80, 30));

        GenerateScramebleBtn.setPreferredSize(new Dimension(100,30));
        GenerateScramebleBtn.setText("Scramble");
        GenerateScramebleBtn.setFocusable(false);
        GenerateScramebleBtn.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent actionEvent) {

                scramblePanel.clearScrambleLabel();
                if(ScrambleLengthInput.getText().trim().isEmpty()){ checkLengthEmpty(); }
                try{
                    
                    int length = Integer.parseInt(ScrambleLengthInput.getText().trim());

                    String NewScramble = sc.createScramble(length);

                    repaintScramblePanel(scramblePanel, NewScramble);

                }catch (NumberFormatException e){

                    if(!ScrambleLengthInput.getText().isEmpty()){JOptionPane.showMessageDialog(null, "Input is not an Integer"); }

                }


            }
        });

        JScrollPane timeTablePanel = new JScrollPane(th);
        timeTablePanel.setPreferredSize(new Dimension(360,90));

        ContentPanel.setLayout(new FlowLayout());
        ContentPanel.add(scramblePanel);
        ContentPanel.add(timerPanel);
        ContentPanel.add(timeTablePanel);

        add(TopPanel, BorderLayout.NORTH);
        add(SidePanel, BorderLayout.WEST);
        add(ContentPanel, BorderLayout.CENTER);
        add(AVGPanel, BorderLayout.EAST);
    }

    private void checkLengthEmpty(){

        if(ScrambleLengthInput.getText().trim().isEmpty()) {
            String input = sc.createScramble(12);
            scramblePanel.createScrambleLabel(input);
//            sc.clearScramble(12);
        }
    }

    private void repaintScramblePanel(ScramblePanel panel, String input){

        panel.createScrambleLabel(input);

    }

}
