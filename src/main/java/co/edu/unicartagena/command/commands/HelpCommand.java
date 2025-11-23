package co.edu.unicartagena.command.commands;

import co.edu.unicartagena.Main;
import co.edu.unicartagena.command.BaseCommand;
import co.edu.unicartagena.command.SimpleCommandMap;

public class HelpCommand extends BaseCommand {
    public HelpCommand() {
        super("help");
    }

    @Override
    public void execute(String[] arg) {
        Main.getLogger().info(String.join(" ", SimpleCommandMap.getCommands().keySet()));
    }
}
