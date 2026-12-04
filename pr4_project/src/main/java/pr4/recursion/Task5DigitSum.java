package pr4.recursion;

import java.util.Scanner;

public final class Task5DigitSum {
    /** Только рекурсия и целочисленная арифметика, без строк и массивов. */
    public static int sumDigits(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным");
        }
        if (n < 10) {
            return (int) n;
        }
        return (int) (n % 10) + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println(sumDigits(input.nextLong()));
        } catch (RuntimeException ex) {
            System.err.println("Ошибка ввода: " + ex.getMessage());
            System.exit(1);
        }
    }
}
