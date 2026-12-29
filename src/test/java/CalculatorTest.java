import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void sum_of_positive_numbers() {
        assertEquals(10, calc.sum(List.of(1, 2, 3, 4)));
    }

    @Test
    void sum_of_empty_list() {
        assertEquals(0, calc.sum(List.of()));
    }

    @Test
    void average_of_positive_numbers() {
        assertEquals(2.5, calc.average(List.of(1, 2, 3, 4)));
    }

    @Test
    void average_of_empty_list() {
        assertEquals(0, calc.average(List.of()));
    }

    @Test
    void sum_rejects_overflow_but_allows_cancellation() {
        assertEquals(Integer.MAX_VALUE, calc.sum(List.of(Integer.MAX_VALUE)));
        assertEquals(Integer.MIN_VALUE, calc.sum(List.of(Integer.MIN_VALUE)));
        assertEquals(Integer.MAX_VALUE, calc.sum(List.of(Integer.MAX_VALUE, 1, -1)));
        assertEquals(Integer.MIN_VALUE, calc.sum(List.of(Integer.MIN_VALUE, -1, 1)));
        assertThrows(ArithmeticException.class, () -> calc.sum(List.of(Integer.MAX_VALUE, 1)));
        assertThrows(ArithmeticException.class, () -> calc.sum(List.of(Integer.MIN_VALUE, -1)));
    }

    @Test
    void average_handles_fractional_negative_and_large_results() {
        assertEquals(-1.5, calc.average(List.of(-1, -2)));
        assertEquals(-0.5, calc.average(List.of(-1, 0)));
        assertEquals((double) Integer.MAX_VALUE, calc.average(List.of(Integer.MAX_VALUE, Integer.MAX_VALUE)));
        assertEquals((double) Integer.MIN_VALUE, calc.average(List.of(Integer.MIN_VALUE, Integer.MIN_VALUE)));
        assertEquals(-0.5, calc.average(List.of(Integer.MAX_VALUE, Integer.MIN_VALUE)));
    }

    @Test
    void sum_and_average_use_iteration_for_non_random_access_lists() {
        List<Integer> numbers = new LinkedList<Integer>() {
            @Override
            public Integer get(int index) {
                fail("Indexed access must not be used");
                return null;
            }
        };
        numbers.addAll(List.of(1, 2, 3, 4));
        assertEquals(10, calc.sum(numbers));
        assertEquals(2.5, calc.average(numbers));
    }

    @Test
    void factorial_checks_long_boundaries() {
        assertEquals(2432902008176640000L, calc.factorial(20));
        assertThrows(ArithmeticException.class, () -> calc.factorial(21));
    }

    @Test
    void factorial_rejects_maximum_promptly() {
        assertTimeoutPreemptively(Duration.ofSeconds(1),
                () -> assertThrows(ArithmeticException.class, () -> calc.factorial(Integer.MAX_VALUE)));
    }

    @Test
    void max_of_positive_numbers() {
        assertEquals(9, calc.max(List.of(3, 9, 1, 7)));
    }

    @Test
    void max_with_negative_numbers() {
        assertEquals(-1, calc.max(List.of(-5, -1, -3)));
    }

    @Test
    void max_of_empty_list_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.max(List.of()));
    }

    @Test
    void factorial_of_5() {
        assertEquals(120, calc.factorial(5));
    }

    @Test
    void factorial_of_0() {
        assertEquals(1, calc.factorial(0));
    }

    @Test
    void factorial_of_1() {
        assertEquals(1, calc.factorial(1));
    }

    @Test
    void factorial_of_negative_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
    }
}