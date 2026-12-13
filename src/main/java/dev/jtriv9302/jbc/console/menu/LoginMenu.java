package dev.jtriv9302.jbc.console.menu;

import dev.jtriv9302.jbc.console.menu_item.ExitMenuItem;

public class LoginMenu extends Menu {
    private static  LoginMenu instance;
    public static LoginMenu getInstance() {
        if (instance == null) {
            instance = new LoginMenu();
        }
        return instance;
    }

    private LoginMenu() {

        this.addMenuItem(new ExitMenuItem());
    }

    @Override
    public void executeMenuItem(int index) {
        this.getMenuItem(index).getAction().action();
    }
}
