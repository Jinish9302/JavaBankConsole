package dev.jtriv9302.jbc.console.menu_actions;

import dev.jtriv9302.jbc.console.menu.LoginMenu;
import dev.jtriv9302.jbc.console.menu.MainMenu;
import dev.jtriv9302.jbc.console.menu.Menu;

import java.util.Scanner;

public class LoginAction implements Action {
    private static LoginAction instance;
    private LoginAction() {}
    public static LoginAction getInstance() {
        if (instance == null) {
            instance = new LoginAction();
        }
        return instance;
    }
    @Override
    public Menu action() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        return MainMenu.getInstance();
    }
}
