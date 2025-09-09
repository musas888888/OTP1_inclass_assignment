package org.example;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    private TemperatureConverter converter;

    @BeforeEach
    void setUp() {
        converter = new TemperatureConverter();
    }

    // --- fahrenheitToCelsius tests ---

    @Test
    void fToC_freezingPoint() {
        // 32°F = 0°C
        double result = converter.fahrenheitToCelsius(32.0);
        assertEquals(0.0, result, 1e-9);
    }

    @Test
    void fToC_boilingPoint() {
        // 212°F = 100°C
        double result = converter.fahrenheitToCelsius(212.0);
        assertEquals(100.0, result, 1e-9);
    }

    @Test
    void fToC_randomValue() {
        // 98.6°F ≈ 37°C
        double result = converter.fahrenheitToCelsius(98.6);
        assertEquals(37.0, result, 1e-6); // allow tiny rounding difference
    }

    // --- celsiusToFahrenheit tests ---

    @Test
    void cToF_freezingPoint() {
        // 0°C = 32°F
        double result = converter.celsiusToFahrenheit(0.0);
        assertEquals(32.0, result, 1e-9);
    }

    @Test
    void cToF_boilingPoint() {
        // 100°C = 212°F
        double result = converter.celsiusToFahrenheit(100.0);
        assertEquals(212.0, result, 1e-9);
    }

    @Test
    void cToF_randomValue() {
        // 37°C ≈ 98.6°F
        double result = converter.celsiusToFahrenheit(37.0);
        assertEquals(98.6, result, 1e-6);
    }

    // --- isExtremeTemperature tests ---

    @Test
    void extreme_belowMinus40_isTrue() {
        assertTrue(converter.isExtremeTemperature(-40.1));
    }

    @Test
    void extreme_exactMinus40_isFalse() {
        // “below -40” is extreme; exactly -40 is NOT extreme
        assertFalse(converter.isExtremeTemperature(-40.0));
    }

    @Test
    void extreme_above50_isTrue() {
        assertTrue(converter.isExtremeTemperature(50.1));
    }

    @Test
    void extreme_exact50_isFalse() {
        // “above 50” is extreme; exactly 50 is NOT extreme
        assertFalse(converter.isExtremeTemperature(50.0));
    }

    @Test
    void extreme_normalRoomTemp_isFalse() {
        assertFalse(converter.isExtremeTemperature(22.0));
    }
}

