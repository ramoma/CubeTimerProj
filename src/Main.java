import Views.*;
import Backend.*;

import java.awt.*;

public class Main {
    static void main(String[] args) {

        Runnable doRun = () -> {
            try{
                MainWindow MainWindow = new MainWindow();
                MainWindow.setVisible(true);
            }catch(Exception e){
                e.printStackTrace();
            }

        };

        EventQueue.invokeLater(doRun);
    }
}
