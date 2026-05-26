package enums;

import views.GameMenu;
import views.GameMenuView;
import views.MainMenuView;

import java.util.Scanner;

public enum Menu {

    MAIN(new MainMenuView()),
    GAME(new GameMenuView());

    private final GameMenu menu;

    Menu(GameMenu menu) {
        this.menu = menu;
    }

    public void checkCommand(Scanner scanner) {
        menu.check(scanner);
    }
}