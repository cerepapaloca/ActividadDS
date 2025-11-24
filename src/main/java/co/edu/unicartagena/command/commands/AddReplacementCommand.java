package co.edu.unicartagena.command.commands;

import co.edu.unicartagena.Main;
import co.edu.unicartagena.command.BaseCommand;
import co.edu.unicartagena.entity.Replacement;

import java.util.UUID;

public class AddReplacementCommand extends BaseCommand {

    public AddReplacementCommand() {
        super("AddReplacement");
    }

    @Override
    public void execute(String[] arg) {
        if (arg.length >= 2) {
            UUID uuid = UUID.randomUUID();
            Replacement replacement = new Replacement(uuid, arg[0], arg[1]);
            if (arg.length >= 3){
                replacement.setAmount(Integer.parseInt(arg[2]));
                replacement.setCost(Integer.parseInt(arg[3]));
                Main.mapReplacement.put(uuid, replacement);
            }else {
                Main.mapReplacement.put(uuid, replacement);
            }
            Main.getLogger().info("Se añadio correctamente");
        }else{
            Main.getLogger().error("Falta argumentos: <name> <brand> [amount] [cost]");
        }
    }
}
