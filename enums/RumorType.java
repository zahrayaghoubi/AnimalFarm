package enums;

public enum RumorType {
    LAZY("lazy"),
    CORRUPT("corrupt"),
    LIAR("liar"),
    REBELLIOUS("rebellious");

    final private String name ;

    RumorType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static RumorType from(String s) {
        for (RumorType r : values()) {
            if (r.name.equals(s)) return r;
        }
        return null;
    }
}
