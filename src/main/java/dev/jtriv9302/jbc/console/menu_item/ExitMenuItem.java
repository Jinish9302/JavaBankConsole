package dev.jtriv9302.jbc.console.menu_item;

import dev.jtriv9302.jbc.console.menu_actions.Action;
import dev.jtriv9302.jbc.console.menu_actions.ExitAction;

public class ExitMenuItem extends MenuItem {
    public ExitMenuItem() {
        super("Exit");
    }

    @Override
    public Action getAction() {
        return ExitAction.getInstance();
    }
}
