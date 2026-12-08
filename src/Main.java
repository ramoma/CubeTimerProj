import Views.*;
import Backend.*;

import java.awt.*;

public class Main {
    static void main(String[] args) {

//        ScrambleCreator sc = new ScrambleCreator();
//        System.out.println(sc.createScramble(7));

        Runnable doRun = new Runnable(){
            public void run(){
                try{
                    MainWindow MainWindow = new MainWindow();
                    MainWindow.setVisible(true);
                }catch(Exception e){
                    e.printStackTrace();
                }

            }
        };

        EventQueue.invokeLater(doRun);
    }
}
