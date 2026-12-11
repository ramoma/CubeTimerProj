package Views;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

public class ScramblePanel extends JPanel {

    private static JLabel ScrambleLabel = new JLabel();

    ScramblePanel(){

        ScrambleLabel.setPreferredSize(new Dimension(360, 85));
        ScrambleLabel.setFont(new Font("JetBrains Mono", Font.BOLD, 15));

        setPreferredSize(new Dimension(400,90));
//        setBackground(Color.RED);
        setLayout(new FlowLayout());

        add(ScrambleLabel);

    }

    public void createScrambleLabel(String input){

        String html = "<html><body style=\" width=1spx; \" >";
        ScrambleLabel.setText(String.format("%s %s",html, input));

    }

    public void clearScrambleLabel(){
        remove(ScrambleLabel);
        repaint();
        revalidate();
        ScrambleLabel.setText("");
        add(ScrambleLabel);


    }

}
