package filter;

import core.LogFilter;
import core.LogLevel;
import core.LogMessage;

public class LevelFilter implements LogFilter {
    private LogLevel level;

    public void setLevel() {
        this.level= LogLevel.DEBUG;
    }

    public LevelFilter() {
        this(LogLevel.DEBUG);
    }

    public LevelFilter(LogLevel level) {
        this.level = level;
    }

    public boolean shouldLog(LogMessage message) {
        return message.getLevel().isGreaterOrEqual(this.level);
    }

}
