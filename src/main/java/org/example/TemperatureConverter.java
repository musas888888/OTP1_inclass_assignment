package org.example;


public class TemperatureConverter {

    /**
     * Convert Fahrenheit to Celsius.
     * Formula: (F - 32) * 5/9
     */
    public double fahrenheitToCelsius(double f) {
        return (f - 32.0) * 5.0 / 9.0;
    }

    /**
     * Convert Celsius to Fahrenheit.
     * Formula: (C * 9/5) + 32
     */
    public double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32.0;
    }

    /**
     * Extreme temperature in Celsius:
     *  - below -40°C  OR  above 50°C
     */
    public boolean isExtremeTemperature(double celsius) {
        return celsius < -40.0 || celsius > 50.0;
    }
}

