package main;

import appender.ConsoleAppender;
import core.*;
import filter.LevelFilter;

public class LoggingDemo {
    public static void main(String[] args) {
//        LoggerImp logger = new LoggerImp("Normal");
//        logger.debug("this is okay");

//        Logger logger2 = new LoggerImp("FilterLogger");
//
//
//        LevelFilter levelFilter = new LevelFilter(LogLevel.WARNING);
//        ((LoggerImp) logger2).addFilter(levelFilter);
//        logger2.debug("This debug message will be filtered out");
//        logger2.info("This info message will be filtered out");
//        logger2.warning("This warning message will be shown");
//        logger2.error("This error message will be shown");

//        LoggerImp appenderCheck = new LoggerImp("Appender" , false);
//
//        LogAppender appender = new ConsoleAppender(LogLevel.INFO);
//        appenderCheck.addApender(appender);
//        appenderCheck.debug("This debug message will be filtered out");
//        appenderCheck.info("This info message will be filtered out");
//        appenderCheck.warning("This warning message will be shown");
//        appenderCheck.error("This error message will be shown");


        System.out.println("5. Thread Safety Demo:");
        System.out.println("----------------------");

        Logger logger = new LoggerImp("ThreadSafeLogger");

        // Create multiple threads logging simultaneously
        Thread[] threads = new Thread[100];
        for (int i = 0; i < 100; i++) {
            final int threadId = i;
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 3; j++) {
                    logger.info("Thread " + threadId + " - Message " + j);
                    try {
                        Thread.sleep(100); // Small delay to increase concurrency
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("All threads completed - check for any mixed-up messages above");
        System.out.println();



    }
}
