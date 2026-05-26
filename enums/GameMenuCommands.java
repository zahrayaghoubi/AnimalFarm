package enums;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum GameMenuCommands {

    SHOWTURN("^\\s*show\\s*turn\\s*$"),

    SHOWDETAILS("^\\s*show\\s+animals\\s+details\\s*$"),

    VOTEGOV("^\\s*vote\\s*-t\\s*(.*?)\\s*$"),

    VOTEGOVERNOR("^\\s*vote\\s*governor\\s*-id\\s*(\\d+)\\s*$"),

    WORK("^\\s*work\\s*-h\\s*(-?\\d+)\\s*$"),

    SPREADRUMOR(
            "^\\s*spread\\s*rumor\\s*-t\\s*(\\d+)\\s*-r\\s*(.*?)\\s*$"
    ),

    CHOOSESHERIFF(
            "^\\s*choose\\s*a\\s*new\\s*sheriff\\s*-id\\s*(\\d+)\\s*$"
    ),

    SETTRADERATE(
            "^\\s*set\\s*trade\\s*rate\\s*-p\\s*(-?\\d+)\\s*$"
    ),

    SHOWRULES("^\\s*show\\s*rules\\s*$"),

    CHANGERULE(
            "^\\s*change\\s*rule\\s*-from\\s*\"\\s*(.*?)\\s*\"\\s*-to\\s*\"\\s*(.*?)\\s*\"\\s*$"
    ),

    SHOWGOVERNORSHISTORY(
            "^\\s*show\\s+governors\\s+history\\s*$"
    ),

    REBEL(
            "^\\s*rebel\\s*-n\\s*(.*?)\\s*-t\\s*(.*?)\\s*$"
    ),

    BACK("^\\s*back\\s*to\\s*main\\s*menu\\s*$");

    private final String regex;

    GameMenuCommands(String regex) {
        this.regex = regex;
    }

    public Matcher getMatcher(String input) {

        Matcher matcher =
                Pattern.compile(regex, Pattern.CASE_INSENSITIVE)
                        .matcher(input);

        if (matcher.matches())
            return matcher;

        return null;
    }
}