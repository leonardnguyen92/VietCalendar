package com.vietcalendar.engine.common.exception;

import java.io.Serial;
import java.time.LocalDate;

public class UnsupportedDateRangeException extends CalendarEngineException {

    @Serial
    private static final long serialVersionUID = 1L;

    public static final String DEFAULT_ERROR_CODE = "UNSUPPORTED_DATE_RANGE";

    private final LocalDate targetDate;
    private final LocalDate minSupportedDate;
    private final LocalDate maxSupportedDate;

    public UnsupportedDateRangeException(String message) {
        super(DEFAULT_ERROR_CODE, message);
        this.targetDate = null;
        this.minSupportedDate = null;
        this.maxSupportedDate = null;
    }

    public UnsupportedDateRangeException(String message, Throwable cause) {
        super(DEFAULT_ERROR_CODE, message, cause);
        this.targetDate = null;
        this.minSupportedDate = null;
        this.maxSupportedDate = null;
    }

    public UnsupportedDateRangeException(LocalDate targetDate, LocalDate minSupportedDate, LocalDate maxSupportedDate, String message) {
        super(DEFAULT_ERROR_CODE, formatMessage(targetDate, minSupportedDate, maxSupportedDate, message));
        this.targetDate = targetDate;
        this.minSupportedDate = minSupportedDate;
        this.maxSupportedDate = maxSupportedDate;
    }

    public UnsupportedDateRangeException(LocalDate targetDate, LocalDate minSupportedDate, LocalDate maxSupportedDate, String message, Throwable cause) {
        super(DEFAULT_ERROR_CODE, formatMessage(targetDate, minSupportedDate, maxSupportedDate, message), cause);
        this.targetDate = targetDate;
        this.minSupportedDate = minSupportedDate;
        this.maxSupportedDate = maxSupportedDate;
    }

    private static String formatMessage(LocalDate targetDate, LocalDate minSupportedDate, LocalDate maxSupportedDate, String message) {
        String base = String.format("Date out of supported range [target=%s, supportedRange=[%s .. %s]]",
                targetDate, minSupportedDate, maxSupportedDate);
        return (message == null || message.isBlank()) ? base : base + ": " + message;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public LocalDate getMinSupportedDate() {
        return minSupportedDate;
    }

    public LocalDate getMaxSupportedDate() {
        return maxSupportedDate;
    }
}
