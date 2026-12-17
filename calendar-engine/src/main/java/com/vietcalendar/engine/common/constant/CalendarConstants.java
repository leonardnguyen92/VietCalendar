package com.vietcalendar.engine.common.constant;

import java.time.ZoneId;

/**
 * Shared constants, cycle lengths, and default engine bounds.
 * Các hằng số dùng chung, độ dài chu kỳ và giới hạn mặc định của Engine.
 */
public final class CalendarConstants {

    // Default timezone for Vietnam calendar calculations
    // Múi giờ mặc định cho các tính toán lịch Việt Nam
    public static final String DEFAULT_ZONE_ID = "Asia/Ho_Chi_Minh";
    public static final ZoneId DEFAULT_ZONE = ZoneId.of(DEFAULT_ZONE_ID);

    // Default supported Gregorian/lunar year bounds
    // Giới hạn năm hỗ trợ mặc định của Engine
    public static final int MIN_YEAR = 1900;
    public static final int MAX_YEAR = 2100;

    // Cycle lengths in Ganzhi and calendar calculations
    // Độ dài các chu kỳ trong tính toán Can Chi và lịch
    public static final int HEAVENLY_STEM_CYCLE = 10;
    public static final int EARTHLY_BRANCH_CYCLE = 12;
    public static final int SEXAGENARY_CYCLE = 60;

    // Solar longitude and solar term constants (degrees and count)
    // Hằng số kinh độ Mặt Trời và số lượng tiết khí (độ và tổng số)
    public static final double FULL_CIRCLE_DEGREES = 360.0;
    public static final double SOLAR_TERM_STEP_DEGREES = 15.0;
    public static final double MAJOR_SOLAR_TERM_STEP_DEGREES = 30.0;
    public static final int SOLAR_TERMS_PER_YEAR = 24;

    // Reference epoch and mean synodic month length (days)
    // Mốc JDN tham chiếu và chu kỳ giao hội Mặt Trăng trung bình (ngày)
    public static final double J2000_EPOCH = 2451545.0;
    public static final double MEAN_NEW_MOON_JDE_2000 = 2451550.09766;
    public static final double MEAN_LUNAR_MONTH_DAYS = 29.530588861;

    private CalendarConstants() {
        throw new AssertionError("Cannot instantiate CalendarConstants");
    }
}
