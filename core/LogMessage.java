package core;

import java.time.Instant;

public class LogMessage {
    private final Instant timestamp;
    private final String message;
    private final LogLevel level;
    private final String source;

    public LogMessage(Builder builder) {
        this.timestamp = builder.timestamp;
        this.message = builder.message;
        this.level = builder.level;
        this.source = builder.source;
    }

    public LogLevel getLevel() {
        return this.level;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getSource() {
        return source;
    }

    public static class Builder {
        private Instant timestamp = Instant.now();
        private String message;
        private LogLevel level;
        private String source;

        public Builder setMessage(String message) {
            this.message = message;
            return this;
        }

        public Builder setLevel(LogLevel level) {
            this.level = level;
            return this;
        }

        public Builder setSource(String source) {
            this.source = source;
            return this;
        }

        public LogMessage Build() {
            if(message == null || level == null) {
                throw new IllegalStateException();
            }

            return new LogMessage(this);
        }
    }
}
