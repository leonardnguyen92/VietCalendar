package com.vietcalendar.engine.common.exception;

import java.io.Serial;

public class CalendarCalculationException extends CalendarEngineException {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final String DEFAULT_ERROR_CODE = "CALENDAR_CALCULATION_ERROR";

    private final String stage;

    public CalendarCalculationException(String message) {
        super(DEFAULT_ERROR_CODE, message);
        this.stage = null;
    }

    public CalendarCalculationException(String message, Throwable cause) {
        super(DEFAULT_ERROR_CODE, message, cause);
        this.stage = null;
    }

    public CalendarCalculationException(String stage, String message) {
        super(DEFAULT_ERROR_CODE, formatMessage(stage, message));
        this.stage = stage;
    }

    public CalendarCalculationException(String stage, String message, Throwable cause) {
        super(DEFAULT_ERROR_CODE, formatMessage(stage, message), cause);
        this.stage = stage;
    }

    private static String formatMessage(String stage, String message) {
        if (stage == null || stage.isBlank()) {
            return message;
        }
        return String.format("[%s] %s", stage, message);
    }

    public String getStage() {
        return stage;
    }
}
