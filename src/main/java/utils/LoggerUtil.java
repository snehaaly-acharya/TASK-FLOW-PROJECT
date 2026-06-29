package utils;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class LoggerUtil {

    public static Logger getLogger(Class<?> clazz) {
        Logger logger = Logger.getLogger(clazz);
        PropertyConfigurator.configure("src/test/resources/log4j.properties");
        return logger;
    }
}
