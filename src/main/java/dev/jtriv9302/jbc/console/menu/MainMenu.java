package dev.jtriv9302.jbc.console.menu;

import dev.jtriv9302.jbc.console.menu_item.ExitMenuItem;
import dev.jtriv9302.jbc.console.menu_item.LoginMenuItem;

public class MainMenu extends Menu {
    private static MainMenu instance = null;
    public static MainMenu getInstance() {
        if (instance == null) {
            instance = new MainMenu();
        }
        return instance;
    }

    private MainMenu() {
        this.addMenuItem(new LoginMenuItem());
        this.addMenuItem(new ExitMenuItem());
    }


    @Override
    public void executeMenuItem(int index) {
        this.getMenuItem(index).getAction().action();
    }
}
