package appender;

import Formatter.SimpleFormatter;
import core.LogAppender;
import core.LogFormatter;
import core.LogLevel;
import core.LogMessage;
import java.io.PrintStream;

public class ConsoleAppender implements LogAppender {

    private LogLevel level;
    private LogFormatter formatter;
    private PrintStream outputStream;

    public void setLevel(LogLevel level) {
        this.level = level;
    }
    public ConsoleAppender() {
        this(LogLevel.DEBUG);
    }

    public ConsoleAppender(LogLevel level) {
        this.level = level;
        this.formatter = new SimpleFormatter();
        this.outputStream = System.out;
    }

    @Override
    public void append(LogMessage message) {
        if(!isAppend(message.getLevel())) return;

        String formattedMessage = formatter.format(message);

        if (message.getLevel() == LogLevel.ERROR || message.getLevel() == LogLevel.FATAL) {
            System.err.println(formattedMessage);
        } else {
            System.out.println(formattedMessage);
        }
    }

    @Override
    public boolean isAppend(LogLevel level) {
        return level.isGreaterOrEqual(this.level);
    }
}
