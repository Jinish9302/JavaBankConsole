package dev.jtriv9302.jbc.console.menu;
import dev.jtriv9302.jbc.console.menu_item.MenuItem;
import dev.jtriv9302.jbc.exception.MenuItemNotFoundException;

import java.util.ArrayList;
import java.util.List;

public abstract class Menu {
    private List<MenuItem> menuItems;
    public void display() {
        for(int i = 0; i < menuItems.size(); i++) {
            System.out.println((i + 1) + ". " + menuItems.get(i).getName());
        }
    }
    public Menu() {
        menuItems = new ArrayList<>();
    }
    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }
    public MenuItem getMenuItem(int index) {
        if(index >= menuItems.size() || index < 0) {
            throw new MenuItemNotFoundException();
        }
        return menuItems.get(index);
    }
    public abstract void executeMenuItem(int index);
}
