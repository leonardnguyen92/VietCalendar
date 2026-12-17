package com.vietcalendar.engine.common.exception;

import java.io.Serial;

public class InvalidDateException extends CalendarEngineException {
    @Serial
    private static final long serialVersionUID = 1L;

    public static final String DEFAULT_ERROR_CODE = "INVALID_DATE";

    private final int year;
    private final int month;
    private final int day;
    private final boolean leapMonth;

    public InvalidDateException(String message) {
        super(DEFAULT_ERROR_CODE, message);
        this.year = 0;
        this.month = 0;
        this.day = 0;
        this.leapMonth = false;
    }

    public InvalidDateException(String message, Throwable cause) {
        super(DEFAULT_ERROR_CODE, message, cause);
        this.year = 0;
        this.month = 0;
        this.day = 0;
        this.leapMonth = false;
    }

    public InvalidDateException(int year, int month, int day, boolean leapMonth, String message) {
        super(DEFAULT_ERROR_CODE, formatMessage(year, month, day, leapMonth, message));
        this.year = year;
        this.month = month;
        this.day = day;
        this.leapMonth = leapMonth;
    }

    public InvalidDateException(int year, int month, int day, boolean leapMonth, String message, Throwable cause) {
        super(DEFAULT_ERROR_CODE, formatMessage(year, month, day, leapMonth, message), cause);
        this.year = year;
        this.month = month;
        this.day = day;
        this.leapMonth = leapMonth;
    }

    private static String formatMessage(int year, int month, int day, boolean leapMonth, String message) {
        String base = String.format("Invalid date [year=%d, month=%d, day=%d, leapMonth=%s]", year, month, day, leapMonth);
        return (message == null || message.isBlank()) ? base : base + ": " + message;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public boolean isLeapMonth() {
        return leapMonth;
    }
}
