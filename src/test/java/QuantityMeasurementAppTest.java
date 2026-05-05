import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void givenEqualFeetValues_shouldReturnTrue() {
        assertTrue(QuantityMeasurementApp.compareFeet(5.0, 5.0));
    }

    @Test
    void givenDifferentFeetValues_shouldReturnFalse() {
        assertFalse(QuantityMeasurementApp.compareFeet(5.0, 6.0));
    }

    @Test
    void givenEqualInchValues_shouldReturnTrue() {
        assertTrue(QuantityMeasurementApp.compareInch(10.0, 10.0));
    }

    @Test
    void givenDifferentInchValues_shouldReturnFalse() {
        assertFalse(QuantityMeasurementApp.compareInch(10.0, 12.0));
    }
}
