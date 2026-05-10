package core;

public interface Logger {

    void debug(String message);
    void info(String message);
    void warning(String message);
    void error(String message);
    void fatal(String message);

    void log(LogLevel level ,String message);

}
