package dev.jtriv9302.jbc.console.menu_actions;

import dev.jtriv9302.jbc.console.menu.Menu;

public class ExitAction implements Action {
    private static ExitAction instance;
    private ExitAction() {
    }
    public static ExitAction getInstance() {
        if (instance == null) {
            instance = new ExitAction();
        }
        return instance;
    }
    @Override
    public Menu action() {
        System.exit(0);
        return null;
    }
}
