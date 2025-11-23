package co.edu.unicartagena.command;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class BaseCommand {
    private final String label;

    public abstract void execute(String[] arg);
}
