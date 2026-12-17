
package com.vietcalendar.engine.julian.calculator;

import com.vietcalendar.engine.julian.model.JulianDay;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JulianDayCalculatorTest {

    private JulianDayCalculator calculator;

    // Dữ liệu chuẩn thiên văn: Ngày 01/01/2000 tương ứng với JDN = 2451545
    private static final LocalDate DATE_2000_01_01 = LocalDate.of(2000, 1, 1);
    private static final long JDN_2000_01_01 = 2451545L;

    @BeforeEach
    void setUp() {
        // Khởi tạo đối tượng mới trước mỗi hàm @Test để đảm bảo tính độc lập
        calculator = new JulianDayCalculator();
    }

    @Test
    @DisplayName("Chuyển đổi từ LocalDate (2000-01-01) sang JulianDay phải ra 2451545")
    void testToJulianDay_2000_01_01() {
        // Act
        JulianDay result = calculator.toJulianDay(DATE_2000_01_01);

        // Assert
        assertEquals(JDN_2000_01_01, result.value());
    }

    @Test
    @DisplayName("Chuyển đổi ngược từ JulianDay (2451545) sang LocalDate phải ra 2000-01-01")
    void testFromJulianDay_2000_01_01() {
        // Arrange
        JulianDay julianDay = new JulianDay(JDN_2000_01_01);

        // Act
        LocalDate result = calculator.fromJulianDay(julianDay);

        // Assert
        assertEquals(DATE_2000_01_01, result);
    }

    @Test
    @DisplayName("Kiểm tra tính khứ hồi (Round-trip): Đổi sang JDN rồi đổi ngược lại phải giữ nguyên ngày gốc")
    void testRoundTripConversion() {
        JulianDay jdn = calculator.toJulianDay(DATE_2000_01_01);
        LocalDate convertedBack = calculator.fromJulianDay(jdn);

        assertEquals(DATE_2000_01_01, convertedBack);
    }

    @Test
    @DisplayName("Khớp với LocalDate.toEpochDay() trong toàn bộ 1984-2100, và chuyển đổi hai chiều đúng")
    void testMatchesJavaTimeForAllDays() {
        LocalDate end = LocalDate.of(2100, 12, 31);
        for (LocalDate d = LocalDate.of(1984, 1, 1); !d.isAfter(end); d = d.plusDays(1)) {
            JulianDay jdn = calculator.toJulianDay(d);
            assertEquals(d.toEpochDay() + 2440588L, jdn.value(), "toJulianDay " + d);
            assertEquals(d, calculator.fromJulianDay(jdn), "fromJulianDay " + d);
        }
    }
}
