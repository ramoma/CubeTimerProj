package Backend;

import java.util.Random;
import java.util.ArrayList;

public class ScrambleCreator {

    private final String[] Moves = {"L", "R", "U", "D", "F", "B"};
    private Random Turns = new Random();
    private String Scramble = "";
    private ArrayList<String> CreateScrambleString;
    private int counter = 0;

    public String createScramble(int InputLength){

        CreateScrambleString = new ArrayList<>();
        CreateScrambleString.add(createScrambleHelper()) ;

        do{

            String item = createScrambleHelper();

            if(!CreateScrambleString.get(counter).substring(0,1).equals(item.substring(0,1))){

                CreateScrambleString.add(item);
                counter++;

            }


        }while(counter != InputLength);

        Scramble = CreateScrambleString.toString().substring(1,CreateScrambleString.toString().length() - 1);
        CreateScrambleString = null;
        counter = 0;

        return Scramble;
    }

    private String createScrambleHelper(){

        String initMove = Moves[Turns.nextInt(0,6)];
        int initTurns = Turns.nextInt(1,3);
        int makePrime = Turns.nextInt(0,2);

        String item = String.format("%s%d", initMove, initTurns);
        if(makePrime == 1){item += "'";}

        return item;

    }

    public void clearScramble(int InputLength){ Scramble = ""; CreateScrambleString = null;}

}
