package models;

import enums.FarmSystem;
import enums.Menu;
import enums.Phase;

import java.util.ArrayList;

public class Farm {

    public static FarmSystem system = null ;
    public static ArrayList<Animal> animals =new ArrayList<>() ;
    public static Menu menu = Menu.MAIN ;
    public static  boolean hasChosenSheriffToday = false ;
    public static int turnIndex =0 ;
    public static int lastIdAdded = 1 ;
    public static int day = 1 ;
    public static int dictatorshipVotesCount = 0;
    public static ArrayList<Rule> rules = new ArrayList<>();

    public static enums.Phase currentPhase = Phase.NORMAL;
    public static Animal governor = null;
    public static Animal sheriff = null;
    public static Animal getCurrentAnimal() {
        if(turnIndex >= animals.size()) turnIndex = 0 ;
        return animals.get(turnIndex);
    }

    public static int tradeRate = 0;
    public static ArrayList<GovernorRecord> governmentsHistory
            = new ArrayList<>();
    public static void nextTurn() {

        if (animals.isEmpty()) return;

        turnIndex++;

        if (turnIndex >= animals.size()) {
            turnIndex = 0;
        }
    }
    public static void makeRules(){
        Farm.rules.clear();
        Farm.rules.add(new Rule("Whatever goes upon two legs is an enemy." , FarmSystem.DICTATORSHIP)) ;

        Farm.rules.add(new Rule("Whatever goes upon four legs, or has wings, is a friend.",FarmSystem.DEMOCRACY)) ;
        Farm.rules.add(new Rule("No animal shall wear clothes.", FarmSystem.COMMUNISM) ) ;
        Farm.rules.add(new Rule("No animal shall sleep in a bed.", FarmSystem.COMMUNISM) ) ;
        Farm.rules.add(new Rule("No animal shall drink alcohol.",FarmSystem.COMMUNISM)) ;
        Farm.rules.add(new Rule("No animal shall kill any other animal.", FarmSystem.DEMOCRACY) ) ;
        Farm.rules.add(new Rule("All animals are equal.",FarmSystem.COMMUNISM)) ;

    }

}
