import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void success() {
        int res = calculator.divide(10, 2);
        assertEquals(5, res);
    }

    @Test
    void fail() {
        assertThrows(IllegalArgumentException.class, () ->  calculator.divide(10, 0));
    }
}