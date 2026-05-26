package models;

import enums.FarmSystem;
import enums.FarmSystem;

public class GovernorRecord {

    private Animal governor;
    private FarmSystem system;
    private int startedDay;

    public GovernorRecord(
            Animal governor,
            FarmSystem system,
            int startedDay
    ) {
        this.governor = governor;
        this.system = system;
        this.startedDay = startedDay;
    }

    public Animal getGovernor() {
        return governor;
    }

    public FarmSystem getSystem() {
        return system;
    }

    public int getStartedDay() {
        return startedDay;
    }
}
