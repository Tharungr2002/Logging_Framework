package core;

import appender.ConsoleAppender;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class LoggerImp implements Logger{
    private String name;
    private LogLevel level;
    private List<LogAppender> appenderlist;
    private List<LogFilter> filterList;

    public LoggerImp(String name) {
        this(name, true);
    }

    public LoggerImp(String name, boolean addDefaultAppender) {
        this.name = name;
        this.level = LogLevel.DEBUG;
        this.appenderlist = Collections.synchronizedList(new ArrayList<>());
        this.filterList = Collections.synchronizedList(new ArrayList<>());

        if(addDefaultAppender) {
            appenderlist.add(new ConsoleAppender());
        }
    }

    public synchronized void debug(String message){
        log(LogLevel.DEBUG, message);
    }
    public synchronized void info(String message){
        log(LogLevel.INFO, message);
    }
    public synchronized void warning(String message) {
        log(LogLevel.WARNING, message);
    }
    public synchronized void error(String message) {
        log(LogLevel.ERROR, message);
    }
    public synchronized void fatal(String message){
        log(LogLevel.FATAL, message);
    }

    public synchronized void log(LogLevel level , String message) {
        if(!level.isGreaterOrEqual(this.level)) {
            return;
        }

        LogMessage logMessage = new LogMessage.Builder().setMessage(message)
                .setLevel(level).setSource(getCallingClass()).Build();


        for(LogFilter filters : filterList) {
            if(!filters.shouldLog(logMessage)){
                System.out.println("cannot be");
                return;
            }
        }

        for(LogAppender appender : appenderlist) {
            if (appender.isAppend(level)) {
                appender.append(logMessage);
            }
        }


    }

    public synchronized void setLevel(LogLevel level) {
        this.level = level;
    }

    public synchronized void addFilter(LogFilter filter) {
        filterList.add(filter);
    }

    public synchronized void addApender(LogAppender appender) {
        appenderlist.add(appender);
    }

    public String getCallingClass() {
        StackTraceElement[] st = Thread.currentThread().getStackTrace();
        if(st.length > 3) {
            String className = st[3].getClassName();
            String methodName = st[3].getMethodName();
            return className + " " + methodName;
        }
        return "";
    }

}
