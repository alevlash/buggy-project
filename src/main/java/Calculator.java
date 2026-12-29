import java.util.List;

/**
 * A simple calculator that performs basic arithmetic operations on lists of numbers.
 */
public class Calculator {

    /**
     * Returns the sum of all numbers in the list.
     * Throws ArithmeticException if the result does not fit in an int.
     */
    public int sum(List<Integer> numbers) {
        return Math.toIntExact(sumAsLong(numbers));
    }

    private long sumAsLong(List<Integer> numbers) {
        long total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    /**
     * Returns the average of all numbers in the list.
     */
    public double average(List<Integer> numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        return (double) sumAsLong(numbers) / numbers.size();
    }

    /**
     * Returns the maximum value in the list.
     * Throws IllegalArgumentException if the list is empty.
     */
    public int max(List<Integer> numbers) {
        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty");
        }
        int max = Integer.MIN_VALUE;
        for (int n : numbers) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }

    /**
     * Returns the factorial of n.
     * Throws IllegalArgumentException if n is negative, or ArithmeticException
     * if the result does not fit in a long.
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n > 20) {
            throw new ArithmeticException("long overflow");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}