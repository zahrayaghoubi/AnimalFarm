package enums;

public enum Role {
    WORKER("worker"),
    GOVERNOR("governor"),
    PROPAGANDA("propaganda"),
    SHERIFF("sheriff");

    final private String name ;

    Role(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
