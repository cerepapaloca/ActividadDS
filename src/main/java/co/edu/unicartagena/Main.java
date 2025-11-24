package co.edu.unicartagena;

import co.edu.unicartagena.command.SimpleCommandMap;
import co.edu.unicartagena.command.commands.AddReplacementCommand;
import co.edu.unicartagena.command.commands.HelpCommand;
import co.edu.unicartagena.command.commands.SeeReplacementCommand;
import co.edu.unicartagena.entity.Replacement;
import lombok.Getter;

import java.util.HashMap;
import java.util.UUID;

public class Main {
    @Getter
    private final static ImpLogger logger = new ImpLogger();
    public static HashMap<UUID, Replacement> mapReplacement = new HashMap<>();

    public static void main(String[] args) {
        SimpleCommandMap map = new SimpleCommandMap();

        map.register(
                new HelpCommand(),
                new AddReplacementCommand(),
                new SeeReplacementCommand()
        );
        Thread consoleThread = new Thread(new ConsoleListener(map));
        consoleThread.start();
    }
}