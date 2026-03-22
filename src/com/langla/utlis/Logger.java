package com.langla.utlis;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    // ANSI Colors
    public static final String RESET = "\u001B[0m";

    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Bold colors
    public static final String GREEN_BOLD = "\033[1;32m";
    public static final String RED_BOLD = "\033[1;31m";
    public static final String YELLOW_BOLD = "\033[1;33m";
    public static final String BLUE_BOLD = "\033[1;34m";

    private static String time() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    private static void log(String color, String level, String msg) {
        System.out.println(color + "[" + level + "] [" + time() + "] " + msg + RESET);
    }

    public static void info(String msg) {
        log(GREEN, "INFO", msg);
    }

    public static void warning(String msg) {
        log(YELLOW, "WARN", msg);
    }

    public static void error(String msg) {
        log(RED, "ERROR", msg);
    }

    public static void debug(String msg) {
        log(PURPLE, "DEBUG", msg);
    }

    public static void message(String msg) {
        log(CYAN, "MESSAGE", msg);
    }

    public static void success(String msg) {
        log(GREEN_BOLD, "SUCCESS", msg);
    }

    public static void logException(Throwable e) {
        System.out.println(RED_BOLD + "========== EXCEPTION ==========" + RESET);
        System.out.println(RED + e.toString() + RESET);

        for (StackTraceElement el : e.getStackTrace()) {
            System.out.println(RED + "    at " + el.toString() + RESET);
        }

        System.out.println(RED_BOLD + "================================" + RESET);
    }
}