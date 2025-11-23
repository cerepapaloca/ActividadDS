package co.edu.unicartagena.command;

import co.edu.unicartagena.Main;
import lombok.Getter;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SimpleCommandMap {
    @Getter
    private static final Map<String, BaseCommand> commands = new HashMap<>();

    public void register(BaseCommand... executor) {
        for (BaseCommand exe : executor){
            commands.put(exe.getLabel(), exe);
        }
    }

    public void dispatch(String input) {
        if (input.trim().isEmpty()) return;

        String[] split = input.split(" ");
        String label = split[0];
        String[] args = Arrays.copyOfRange(split, 1, split.length);

        BaseCommand exec = commands.get(label);
        if (exec != null) {
            exec.execute(args);
        } else {
            Main.getLogger().info("Comando desconocido: " + label);
        }
    }
}
