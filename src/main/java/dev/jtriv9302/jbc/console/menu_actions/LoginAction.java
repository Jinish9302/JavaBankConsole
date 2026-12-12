package dev.jtriv9302.jbc.console.menu_actions;

import dev.jtriv9302.jbc.console.menu.LoginMenu;
import dev.jtriv9302.jbc.console.menu.Menu;

public class LoginAction implements Action {
    private static LoginAction instance;
    private LoginAction() {
    }
    public static LoginAction getInstance() {
        if (instance == null) {
            instance = new LoginAction();
        }
        return instance;
    }
    @Override
    public Menu action() {
        return LoginMenu.getInstance();
    }
}
