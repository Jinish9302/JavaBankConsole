package dev.jtriv9302.jbc.exception;

public class MenuItemNotFoundException extends RuntimeException {
    public MenuItemNotFoundException(String message) {
        super(message);
    }
    public MenuItemNotFoundException() {
        super("Menu item not found");
    }
}
