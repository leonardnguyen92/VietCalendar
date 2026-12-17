package com.vietcalendar.engine.julian.calculator;

import java.time.LocalDate;

import com.vietcalendar.engine.julian.model.JulianDay;

public class JulianDayCalculator {

    public JulianDay toJulianDay(LocalDate date) {
        int month = date.getMonthValue();
        int year = date.getYear();
        int day = date.getDayOfMonth();
        int a = Math.floorDiv((14 - month), 12);
        int y = year + 4800 - a;
        int m = month + 12 * a - 3;
        long jdn = day + Math.floorDiv((153 * m + 2), 5) + 365L * y + Math.floorDiv(y, 4) - Math.floorDiv(y, 100)
                + Math.floorDiv(y, 400) - 32045;
        return new JulianDay(jdn);
    }

    public LocalDate fromJulianDay(JulianDay jdn) {
        int julianDay = Math.toIntExact(jdn.value());
        int a = julianDay + 32044;
        int b = Math.floorDiv((4 * a + 3), 146097);
        int c = a - Math.floorDiv((146097 * b), 4);
        int d = Math.floorDiv((4 * c + 3), 1461);
        int e = c - Math.floorDiv((1461 * d), 4);
        int m = Math.floorDiv((5 * e + 2), 153);
        int day = e - Math.floorDiv((153 * m + 2), 5) + 1;
        int month = m + 3 - 12 * (Math.floorDiv(m, 10));
        int year = 100 * b + d - 4800 + Math.floorDiv(m, 10);

        return LocalDate.of(year, month, day);
    }

}
