package dev.jtriv9302.jbc.console.menu_item;

import dev.jtriv9302.jbc.console.menu_actions.Action;

public abstract class MenuItem {
    private String name;
    protected MenuItem(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public abstract Action getAction();
}
