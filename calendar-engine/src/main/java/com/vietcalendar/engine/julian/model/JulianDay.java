package com.vietcalendar.engine.julian.model;

public record JulianDay(long value) implements Comparable<JulianDay> {

    public JulianDay plusDays(long days) {
        return new JulianDay(value + days);
    }

    public long daysUntil(JulianDay other) {
        return other.value() - value;
    }

    @Override
    public int compareTo(JulianDay other) {
        return Long.compare(value, other.value());
    }
}
