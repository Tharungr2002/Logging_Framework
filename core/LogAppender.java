package core;

public interface LogAppender {

    void append(LogMessage message);
    boolean isAppend(LogLevel level);
    void setLevel(LogLevel level);


}
