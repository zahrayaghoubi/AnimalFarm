package views;

import models.Farm;

import java.util.Scanner;

public class AppView {
    public static void run(){
        Scanner scanner = new Scanner(System.in);
        do {
            Farm.menu.checkCommand(scanner);
        } while (true);
    }
}
