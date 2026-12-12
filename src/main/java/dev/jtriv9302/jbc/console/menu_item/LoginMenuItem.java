package dev.jtriv9302.jbc.console.menu_item;

import dev.jtriv9302.jbc.console.menu_actions.Action;
import dev.jtriv9302.jbc.console.menu_actions.LoginAction;

public class LoginMenuItem extends MenuItem {
    public LoginMenuItem() {
        super("Login");
    }

    @Override
    public Action getAction() {
        return LoginAction.getInstance();
    }
}
