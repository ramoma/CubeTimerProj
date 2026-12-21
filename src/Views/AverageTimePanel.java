package Views;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.FlowLayout;

public class AverageTimePanel extends JPanel {

    private static JPanel AVGContainer = new JPanel();
    private static JLabel AVGTitle = new JLabel();
    private static JLabel AVGLabel = new JLabel();
    private static double rowSum = 0.0;

    public AverageTimePanel(){

        setPreferredSize(new Dimension(130,200));
//        setBackground(Color.BLUE);

        AVGContainer.setPreferredSize(new Dimension(130,200));
//        AVGContainer.setBackground(Color.GREEN);
        AVGContainer.setLayout(new FlowLayout());

        AVGTitle.setPreferredSize(new Dimension(120, 30));
        AVGTitle.setText("AVG. Time");

        AVGLabel.setPreferredSize(new Dimension(120, 30));
        AVGLabel.setText("0.0");

        AVGContainer.add(AVGTitle);
        AVGContainer.add(AVGLabel);

        add(AVGContainer);

    }

    public void calculateAverage(DefaultTableModel tm){

        System.out.println("this is being calculated");

        int rowCount = tm.getRowCount();
        System.out.println(rowCount);

        for(int i = 0; i < rowCount; i++){

            rowSum += Double.parseDouble(tm.getValueAt(i,1).toString().substring(2));

        }


        AVGLabel.setText(String.format("%.2f", rowSum / rowCount));
        System.out.println(AVGLabel.getText());
    }

}
