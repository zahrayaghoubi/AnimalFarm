package enums;

public enum Type {
    DOG("dog",1.5,1.8,70.0,70.0,30.0,30.0,30.0) ,
    PIG("pig",0.8,2.0,70.0,70.0,30.0,30.0,30.0) ,
    HORSE("horse",1.8,1.5,30.0,30.0,70.0,70.0,70.0) ,
    COW("cow",2.5,1.2,30.0,30.0,70.0,70.0,70.0),
    SHEEP("sheep",3.0,1.0,30.0,30.0,70.0,70.0,70.0) ;

    final String nameOfType;
    final double fullnessRate;
    final double popRate ;
    final double OpinionToDog;
    final double OpinionToPig;
    final double OpinionToHorse;
    final double OpinionToCow;
    final double OpinionToSheep;

    Type(String nameOfType, double fullnessRate, double popRate, double opinionToDog, double opinionToPig, double opinionToHorse, double opinionToCow, double opinionToSheep) {
        this.nameOfType = nameOfType;
        this.fullnessRate = fullnessRate;
        this.popRate = popRate;
        OpinionToDog = opinionToDog;
        OpinionToPig = opinionToPig;
        OpinionToHorse = opinionToHorse;
        OpinionToCow = opinionToCow;
        OpinionToSheep = opinionToSheep;
    }

    public String getNameOfType() {
        return nameOfType;
    }

    public double getFullnessRate() {
        return fullnessRate;
    }

    public double getPopRate() {
        return popRate;
    }

    public double getOpinionToDog() {
        return OpinionToDog;
    }

    public double getOpinionToPig() {
        return OpinionToPig;
    }

    public double getOpinionToHorse() {
        return OpinionToHorse;
    }

    public double getOpinionToCow() {
        return OpinionToCow;
    }

    public double getOpinionToSheep() {
        return OpinionToSheep;
    }
}
