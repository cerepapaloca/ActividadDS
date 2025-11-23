package co.edu.unicartagena;

import java.util.logging.ConsoleHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class ImpLogger implements BasicLogger {

    private static final Logger logger = Logger.getLogger("MyServer");

    static {
        logger.setUseParentHandlers(false);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(new SimpleFormatter());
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
