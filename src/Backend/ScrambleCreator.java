package Backend;

import java.util.Random;

public class ScrambleCreator {

    private final String[] Moves = {"L", "R", "U", "D", "F", "B"};
    private Random Turns = new Random();
    private String Scramble = "";
    private StringBuilder CreateScrambleString;

    public String createScramble(int InputLength){

        if(!Scramble.isEmpty()){ Scramble = ""; }
        CreateScrambleString = new StringBuilder(Scramble);
        System.out.println(CreateScrambleString.toString());

        for(int i = 0; i < InputLength; ++i){

            String initMove = Moves[Turns.nextInt(0,6)];
            int initTurns = Turns.nextInt(1,3);

            CreateScrambleString.append(String.format("%s%d ",initMove ,initTurns ));

        }

        Scramble = CreateScrambleString.toString();
        CreateScrambleString = null;
        return Scramble;
    }

    public void clearScramble(int InputLength){ Scramble = ""; CreateScrambleString = null;}

}
