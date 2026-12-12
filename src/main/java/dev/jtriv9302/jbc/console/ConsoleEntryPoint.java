package dev.jtriv9302.jbc.console;

import dev.jtriv9302.jbc.console.menu.MainMenu;
import dev.jtriv9302.jbc.console.menu.Menu;
import dev.jtriv9302.jbc.exception.MenuItemNotFoundException;

import java.util.Scanner;

public class ConsoleEntryPoint {
    public static void start() {
        Menu menu = MainMenu.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            menu.display();
            System.out.print("Choose an option: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String input = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid option: "+exception.getMessage());
                continue;
            }

            int index = choice - 1;
            try {
                menu.executeMenuItem(index);
                Menu nextMenu = menu instanceof MainMenu
                        ? menu.getMenuItem(index).getAction().action()
                        : null;
                if (nextMenu != null) {
                    menu = nextMenu;
                }
            } catch (MenuItemNotFoundException exception) {
                System.out.println("Invalid option: "+exception.getMessage());
            }
        }
    }
}
