package enums;

public enum FarmSystem {
    DEMOCRACY("democracy") ,
    COMMUNISM("communism") ,
    DICTATORSHIP("dictatorship") ;

    final String name ;

    FarmSystem(String name) {
        this.name = name;
    }
}
