package models;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List ;

import enums.FarmSystem;
import enums.Role;
import enums.Type;

import java.util.HashMap;

public class Animal {

    private int id = 0 ;
    private final Type type ;
    private Role role ;
    private String name;
    private String nameOfType;

    private final double fullnessRate ;
    private final double popRate ;
    private double fullness = 100d;
    private double popularity ;

    private boolean isDead = false ;
    private FarmSystem systemChoice =null ;
    private int voteCount ;

    private boolean rebellious=false;
    private boolean liar=false;
    private boolean corrupt=false;
    private boolean theyEverAssumeHimLazy = false ;
    private int idOfAssumer = -1 ;
    private boolean lazy=false;

    private HashMap<Type, Double> opinionToAnimal = new HashMap<>();
    private HashMap<FarmSystem, Double> opinionToSystem = new HashMap<>();

    private int dictatorshipVoteOrder = -1;

    private ArrayList<Integer> workHours;


    public Animal(Type x,String name,Role myRole,int id) {
        this.name = name;
        this.id = id ;
        this.role = myRole ;
        this.type = x ;
        this.nameOfType = x.getNameOfType()  ;
        this.fullnessRate= x.getFullnessRate();
        this.popRate = x.getPopRate() ;

        this.opinionToAnimal.put( Type.DOG , x.getOpinionToDog());
        this.opinionToAnimal.put(Type.PIG,x.getOpinionToPig());
        this.opinionToAnimal.put(Type.HORSE,x.getOpinionToHorse());
        this.opinionToAnimal.put(Type.COW,x.getOpinionToCow());
        this.opinionToAnimal.put(Type.SHEEP,x.getOpinionToSheep());

        this.opinionToSystem.put(FarmSystem.DICTATORSHIP,50d) ;
        this.opinionToSystem.put(FarmSystem.COMMUNISM,50d) ;
        this.opinionToSystem.put(FarmSystem.DEMOCRACY,50d) ;
        this.workHours = new ArrayList<>(Collections.nCopies(2000, 0));
    }


    public int getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public Role getRole() {
        return role;
    }

    public double getFullnessRate() {
        return fullnessRate;
    }

    public double getPopRate() {
        return popRate;
    }

    public double getFullness() {
        return fullness;
    }

    public boolean isRebellious() {
        return rebellious;
    }

    public boolean isLiar() {
        return liar;
    }

    public boolean isCorrupt() {
        return corrupt;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public boolean isLazy() {
        return lazy;
    }

    public int getIdOfAssumer() {
        return idOfAssumer;
    }

    public void setIdOfAssumer(int idOfAssumer) {
        this.idOfAssumer = idOfAssumer;
    }

    public FarmSystem getSystemChoice() {
        return systemChoice;
    }

    public HashMap<Type, Double> getOpinionToAnimal() {
        return opinionToAnimal;
    }

    public HashMap<FarmSystem, Double> getOpinionToSystem() {
        return opinionToSystem;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public ArrayList<Integer> getWorkHours() {
        return workHours;
    }

    public void setDictatorshipVoteOrder(int dictatorshipVoteOrder) {
        this.dictatorshipVoteOrder = dictatorshipVoteOrder;
    }

    public int getDictatorshipVoteOrder() {
        return dictatorshipVoteOrder;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setFullness(double fullness) {
        if(fullness <= 0 ) {
            this.fullness = 0;
            this.isDead = true;
            return;
        }
        this.fullness = fullness;
    }

    public void setLiar(boolean liar) {
        this.liar = liar;
    }

    public void setCorrupt(boolean corrupt) {
        this.corrupt = corrupt;
    }

    public void setLazy(boolean lazy) {
        this.lazy = lazy;
    }

    public boolean isTheyEverAssumeHimLazy() {
        return theyEverAssumeHimLazy;
    }

    public void setTheyEverAssumeHimLazy(boolean theyEverAssumeHimLazy) {
        this.theyEverAssumeHimLazy = theyEverAssumeHimLazy;
    }

    public void setRebellious(boolean rebellious) {
        this.rebellious = rebellious;
    }

    public void setOpinionToAnimal(HashMap<Type, Double> opinionToAnimal) {
        this.opinionToAnimal = opinionToAnimal;
    }

    public void setOpinionToSystem(HashMap<FarmSystem, Double> opinionToSystem) {
        this.opinionToSystem = opinionToSystem;
    }

    public boolean isDead() {
        return isDead;
    }

    public void setDead(boolean dead) {
        isDead = dead;
    }

    public double getPopularity() {
        return popularity;
    }

    public void setPopularity(double popularity) {
        this.popularity = popularity;
    }

    public String getNameOfType() {
        return nameOfType;
    }

    public void setNameOfType(String nameOfType) {
        this.nameOfType = nameOfType;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public void setSystemChoice(FarmSystem systemChoice) {
        this.systemChoice = systemChoice;
    }

    public void setWorkHours(ArrayList<Integer> workHours) {
        this.workHours = workHours;
    }
}
