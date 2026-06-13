package es.ual.hmis;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversionTemperaturaTest {

    ConversionTemperatura ct = new ConversionTemperatura();
    static final double DELTA = 0.000001;

    @ParameterizedTest
    @CsvFileSource(resources = "/casos_conversion.csv", numLinesToSkip = 1)
    void testConvertTemperature(double temperature, String fromUnit, String toUnit, double expected) {
        double result = ct.convertTemperature(temperature, fromUnit, toUnit);
        if (Double.isNaN(expected)) {
            assertTrue(Double.isNaN(result));
        } else {
            assertEquals(expected, result, DELTA);
        }
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/casos_absolute_minimum.csv", numLinesToSkip = 1)
    void testConvertTemperatureCheckingAbsoluteMinimum(double temperature, String fromUnit, String toUnit, double expected) {
        double result = ct.convertTemperatureCheckingAbsoluteMinimum(temperature, fromUnit, toUnit);
        if (Double.isNaN(expected)) {
            assertTrue(Double.isNaN(result));
        } else {
            assertEquals(expected, result, DELTA);
        }
    }
}