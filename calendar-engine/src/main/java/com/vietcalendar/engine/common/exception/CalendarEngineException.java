package com.vietcalendar.engine.common.exception;

import java.io.Serial;

public class CalendarEngineException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String errorCode;

    public CalendarEngineException(String message) {
        this("CALENDAR_ENGINE_ERROR", message);
    }

    public CalendarEngineException(String message, Throwable cause) {
        this("CALENDAR_ENGINE_ERROR", message, cause);
    }

    public CalendarEngineException(Throwable cause) {
        this("CALENDAR_ENGINE_ERROR", cause != null ? cause.getMessage() : null, cause);
    }

    public CalendarEngineException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public CalendarEngineException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
