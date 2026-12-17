package com.vietcalendar.engine.common.config;

import java.time.ZoneId;
import java.util.Objects;

import com.vietcalendar.engine.common.constant.CalendarConstants;

public final class CalendarEngineConfig {

    private final ZoneId zoneId;
    private final int minYear;
    private final int maxYear;

    public CalendarEngineConfig() {
        this(
                CalendarConstants.DEFAULT_ZONE,
                CalendarConstants.MIN_YEAR,
                CalendarConstants.MAX_YEAR);
    }

    public CalendarEngineConfig(ZoneId zoneId, int minYear, int maxYear) {
        this.zoneId = Objects.requireNonNull(zoneId, "ZoneId must not be null!");
        if (minYear >= maxYear) {
            throw new IllegalArgumentException("minYear " + minYear + " must be less than maxYear " + maxYear);
        }
        this.minYear = minYear;
        this.maxYear = maxYear;
    }

    public ZoneId getZoneId() {
        // Return configured timezone (default: Asia/Ho_Chi_Minh)
        // Trả về múi giờ đã cấu hình (mặc định: Asia/Ho_Chi_Minh)
        return zoneId;
    }

    public int getMinYear() {
        // Return minimum supported year
        // Trả về năm nhỏ nhất được hỗ trợ
        return minYear;
    }

    public int getMaxYear() {
        // Return maximum supported year
        // Trả về năm lớn nhất được hỗ trợ
        return maxYear;
    }

    public boolean isYearSupported(int year) {
        // Check whether target year falls within [minYear, maxYear]
        // Kiểm tra năm cần tính có nằm trong khoảng [minYear, maxYear] hay không
        return year >= minYear && year <= maxYear;
    }
}
