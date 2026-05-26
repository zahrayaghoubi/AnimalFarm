package views;

import controllers.GameMenuController;
import enums.FarmSystem;
import enums.GameMenuCommands;
import enums.Phase;
import models.Farm;
import models.Result;

import java.util.Scanner;
import java.util.regex.Matcher;

public class GameMenuView extends GameMenu{

    private final GameMenuController controller =
            new GameMenuController();
    @Override
    public void check(Scanner scanner) {

        while (Farm.menu != null) {
            if(!scanner.hasNextLine()) System.exit(0);

            System.out.println(controller.showTurn().getMessage());

            String input = scanner.nextLine();

            Matcher matcher;

            Result result = null;



            // work
            matcher = GameMenuCommands.WORK.getMatcher(input);
            if (matcher != null) {

                result = controller.work(
                        matcher.group(1)
                );

            }

            // spread rumor
            else if ((matcher =
                    GameMenuCommands.SPREADRUMOR
                            .getMatcher(input)) != null) {

                result = controller.spreadRumor(
                        matcher.group(1),
                        matcher.group(2)
                );

            }

            // vote gov
            else if ((matcher =
                    GameMenuCommands.VOTEGOV
                            .getMatcher(input)) != null) {

                result = controller.votingForGov(
                        matcher.group(1),
                        Farm.getCurrentAnimal()
                );

            }

            // vote governor
            else if ((matcher =
                    GameMenuCommands.VOTEGOVERNOR
                            .getMatcher(input)) != null&&Farm.system == FarmSystem.DEMOCRACY) {

                result =
                        controller.votingForGovernorDemocracySystem(
                                Farm.getCurrentAnimal(),
                                matcher.group(1)
                        );


            }

            // choose sheriff
            else if ((matcher =
                    GameMenuCommands.CHOOSESHERIFF
                            .getMatcher(input)) != null) {

                result = controller.chooseSheriff(
                        matcher.group(1)
                );

            }

            // set trade rate
            else if ((matcher =
                    GameMenuCommands.SETTRADERATE
                            .getMatcher(input)) != null) {

                result = controller.setTradeRate(
                        matcher.group(1)
                );

            }

            // rebel
            else if ((matcher =
                    GameMenuCommands.REBEL
                            .getMatcher(input)) != null) {

                result = controller.rebel(
                        matcher.group(1),
                        matcher.group(2)
                );

            }

            // show details
            else if (GameMenuCommands.SHOWDETAILS
                    .getMatcher(input) != null) {

                result = controller.showDetails();
            }

            // show rules
            else if (GameMenuCommands.SHOWRULES
                    .getMatcher(input) != null) {

                result = controller.showRules();
            } else if ((matcher = GameMenuCommands.CHANGERULE.getMatcher(input))!=null) {
                result = controller.changeRule(matcher.group(1), matcher.group(2)) ;

            }

            // show governors history
            else if (GameMenuCommands.SHOWGOVERNORSHISTORY
                    .getMatcher(input) != null) {

                result = controller.showGovernorsHistory();
            }

            // back
            else if (GameMenuCommands.BACK
                    .getMatcher(input) != null) {

                controller.backToMainMenu();

                return;
            }

            else {
                if(Farm.currentPhase == Phase.NORMAL)
                    result = new Result(false,
                            "Invalid command",false);
                else if (Farm.currentPhase==Phase.POLITICAL_VOTE) {
                    result = new Result(false,
                            "Only vote command is allowed during political system voting.",false);}
                else if (Farm.currentPhase == Phase.GOVERNOR_VOTE)
                    result = new Result(false,
                            "Only governor vote command is allowed during governor selection.",false);


            }

            System.out.println(result.getMessage());

            nextTurn(result);
        }
    }



    private void nextTurn(Result result) {

        if (!result.shouldPassTurn()) return;


        Farm.turnIndex++;
        if (Farm.turnIndex >= Farm.animals.size()) {
            endOfDay();
        }

    }
    private void endOfDay() {

        controller.distributeFood();

        Farm.turnIndex = 0;

        if (Farm.system == null) {
            Farm.currentPhase = Phase.POLITICAL_VOTE;
        } else {
            Farm.currentPhase = Phase.NORMAL;
        }

        StringBuilder sb = new StringBuilder();
        controller.endOfTheDay1(sb);
        System.out.printf(sb.toString());
        Farm.day++ ;
    }
}