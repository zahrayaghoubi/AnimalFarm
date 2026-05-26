package views;

import controllers.MainMenucontroller;
import controllers.MainMenucontroller;
import enums.MainMenuCommands;
import models.Result;

import java.util.Scanner;
import java.util.regex.Matcher;

public class MainMenuView extends GameMenu {

    private final MainMenucontroller controller =
            new MainMenucontroller();

    @Override
    public void check(Scanner scanner) {
if(!scanner.hasNextLine()) System.exit(0);
        String input = scanner.nextLine().trim();

        Matcher matcher;

        if ((matcher =
                MainMenuCommands.ADD.getMatcher(input)) != null) {

            Result result = controller.addAnimal(
                    matcher.group(1),
                    matcher.group(2),
                    matcher.group(3)
            );

            System.out.println(result.getMessage());
            return;
        }

        if ((matcher =
                MainMenuCommands.START_GAME.getMatcher(input)) != null) {

            Result result = controller.startGame();

            System.out.println(result.getMessage());
            return;
        }

        if ((matcher =
                MainMenuCommands.EXIT.getMatcher(input)) != null) {

            controller.exit();
            return;
        }

        System.out.println("Invalid command");
    }
}