package co.edu.unicartagena;

import co.edu.unicartagena.command.SimpleCommandMap;

import java.util.Scanner;

public record ConsoleListener(SimpleCommandMap commandMap) implements Runnable {

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (!Thread.interrupted()) {
            String input = scanner.nextLine();
            commandMap.dispatch(input);
        }
    }
}
