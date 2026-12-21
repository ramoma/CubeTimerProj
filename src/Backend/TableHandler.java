package Backend;

import Views.AverageTimePanel;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.util.Vector;

public class TableHandler extends JTable{

    private static int count = 0;
    private static DefaultTableModel model;
    private static final AverageTimePanel avgPanel = new AverageTimePanel();

    public TableHandler(){

         model = new DefaultTableModel(new String[]{"Scramble No.", "Time", "Place"},0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        setModel(model);

    }

    public void insertRowData(String time, String place){

        count++;
        System.out.println(model.getRowCount());
        avgPanel.calculateAverage(model);
        model.addRow(new Object[] {count, time, place});


    }

}
