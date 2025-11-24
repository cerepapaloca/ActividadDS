package co.edu.unicartagena;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.*;

public class ImpLogger implements BasicLogger {

    private static final Logger logger = Logger.getLogger("MyServer");

    static {
        logger.setUseParentHandlers(false);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(new Formatter() {
            private final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

            @Override
            public String format(LogRecord record) {
                String time = dateFormat.format(new Date(record.getMillis()));
                String level = record.getLevel().getName();

                // Ajusta niveles como los de Spigot
                if (level.equals("SEVERE")) level = "ERROR";
                else if (level.equals("WARNING")) level = "WARN";

                return String.format("[%s %s]: %s%n", time, level, record.getMessage());
            }
        });
        logger.addHandler(handler);
    }

    @Override
    public void error(String msg) {
        logger.severe(msg);
    }

    @Override
    public void info(String msg) {
        logger.info(msg);
    }

    @Override
    public void waring(String msg) {
        logger.warning(msg);
    }
}
