package Backend;

import java.util.Random;
import java.util.ArrayList;

public class ScrambleCreator {

    private final String[] Moves = {"L", "R", "U", "D", "F", "B"};
    private final Random Turns = new Random();
    private int counter = 0;

    public String createScramble(int InputLength){

        ArrayList<String> createScrambleString = new ArrayList<>();
        createScrambleString.add(createScrambleHelper()) ;

        do{

            String item = createScrambleHelper();

            if(!createScrambleString.get(counter).substring(0,1).equals(item.substring(0,1))){

                createScrambleString.add(item);
                counter++;

            }


        }while(counter != InputLength);

        String scramble = createScrambleString.toString().substring(1, createScrambleString.toString().length() - 1);
        createScrambleString = null;
        counter = 0;

        return scramble;
    }

    private String createScrambleHelper(){

        String initMove = Moves[Turns.nextInt(0,6)];
        int initTurns = Turns.nextInt(1,3);
        int makePrime = Turns.nextInt(0,2);

        String item = String.format("%s%d", initMove, initTurns);
        if(makePrime == 1){item += "'";}

        return item;

    }

}
