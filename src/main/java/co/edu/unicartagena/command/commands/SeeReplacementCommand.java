package co.edu.unicartagena.command.commands;

import co.edu.unicartagena.Main;
import co.edu.unicartagena.command.BaseCommand;
import co.edu.unicartagena.entity.Replacement;

import java.util.Map;
import java.util.UUID;

public class SeeReplacementCommand extends BaseCommand {
    public SeeReplacementCommand() {
        super("SeeReplacement");
    }

    @Override
    public void execute(String[] arg) {
        if (arg.length > 0) {
            UUID uuid;
            try {
                uuid = UUID.fromString(arg[0]);
            } catch (Exception e) {
                Main.getLogger().error("UUID incorrecto");
                return;
            }
            Replacement replacement = Main.mapReplacement.get(uuid);
            Main.getLogger().info(uuid + ": " + replacement);
        }else {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<UUID, Replacement> entry : Main.mapReplacement.entrySet()){
                sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
            Main.getLogger().info(sb.toString());
        }
    }
}
