package enums;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum MainMenuCommands {
    START_GAME("^\\s*start\\s+game\\s*$"),

    ADD("^\\s*add\\s+-n\\s+(\\S+)\\s+-t\\s+(\\S+)\\s+-r\\s+(\\S+)\\s*$"),

    EXIT("^\\s*exit\\s*$");

    private final String regex;

    MainMenuCommands(String regex) {
        this.regex = regex;
    }

    public Matcher getMatcher(String input) {

        Matcher matcher = Pattern
                .compile(this.regex)
                .matcher(input);

        if (matcher.matches())
            return matcher;

        return null;
    }
}
