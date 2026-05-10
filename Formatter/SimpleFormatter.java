package Formatter;

import core.LogAppender;
import core.LogFormatter;
import core.LogMessage;

public class SimpleFormatter implements LogFormatter {

    @Override
    public String format(LogMessage message) {
        return message.getLevel() + " " + message.getMessage() + " "
                + message.getSource() + " " + message.getTimestamp();
    }
}
