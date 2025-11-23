package co.edu.unicartagena;

import co.edu.unicartagena.command.SimpleCommandMap;
import co.edu.unicartagena.command.commands.HelpCommand;
import lombok.Getter;

public class Main {
    @Getter
    private static ImpLogger logger = new ImpLogger();

    public static void main(String[] args) {
        SimpleCommandMap map = new SimpleCommandMap();

        map.register(new HelpCommand());
        Thread consoleThread = new Thread(new ConsoleListener(map));
        consoleThread.start();
    }
}