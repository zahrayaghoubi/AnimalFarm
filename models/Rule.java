package models;

import enums.FarmSystem;

public class Rule {

    private String text;
    private FarmSystem system;

    public Rule(String text, FarmSystem system) {
        this.text = text;
        this.system = system;
    }

    public String getText() {
        return text;
    }

    public FarmSystem getSystem() {
        return system;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setSystem(FarmSystem system) {
        this.system = system;
    }
}