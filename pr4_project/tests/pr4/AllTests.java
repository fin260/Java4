package pr4;

import java.math.BigInteger;
import java.util.Random;
import pr4.recursion.Task4DigitSumCount;
import pr4.recursion.Task5DigitSum;
import pr4.recursion.Task6Primality;
import pr4.recursion.TrialDivisionDemo;

/** Независимые проверки алгоритмов; циклы здесь относятся к тестам. */
public final class AllTests {
    private static int checks;

    private static void check(boolean condition, String message) {
        checks++;
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        for (int k = 1; k <= 4; k++) {
            int[] counts = new int[9 * k + 1];
            int start = (int) Math.pow(10, k - 1);
            for (int n = start; n < start * 10; n++) {
                int sum = 0;
                for (int x = n; x != 0; x /= 10) {
                    sum += x % 10;
                }
                counts[sum]++;
            }
            for (int s = 0; s < counts.length; s++) {
                check(Task4DigitSumCount.countNumbers(k, s)
                        .equals(BigInteger.valueOf(counts[s])), "count: " + k + "," + s);
            }
        }
        BigInteger total = BigInteger.ZERO;
        for (int s = 0; s <= 180; s++) {
            total = total.add(Task4DigitSumCount.countNumbers(20, s));
        }
        check(total.equals(BigInteger.TEN.pow(19).multiply(BigInteger.valueOf(9))),
                "Все 20-значные числа");
        check(Task4DigitSumCount.countNumbers(200, 1800).equals(BigInteger.ONE), "200 девяток");
        check(Task4DigitSumCount.countNumbers(3, -1).signum() == 0, "negative sum");
        check(Task4DigitSumCount.countNumbers(3, 28).signum() == 0, "impossible sum");
        check(Task5DigitSum.sumDigits(0) == 0, "zero digit");
        check(Task5DigitSum.sumDigits(9876543210L) == 45, "digit sum");
        check(Task5DigitSum.sumDigits(Long.MAX_VALUE) == 88, "long digit sum");
        try {
            Task5DigitSum.sumDigits(-1);
            throw new AssertionError("negative input accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }
        boolean[] composite = new boolean[200001];
        for (int p = 2; p * p < composite.length; p++) {
            if (!composite[p]) {
                for (int n = p * p; n < composite.length; n += p) {
                    composite[n] = true;
                }
            }
        }
        check(!Task6Primality.isPrime(0) && !Task6Primality.isPrime(1), "0 and 1");
        for (int n = 2; n < composite.length; n++) {
            check(Task6Primality.isPrime(n) == !composite[n], "sieve: " + n);
        }
        int[] tricky = {561, 1105, 1729, 2047, 1373653, 25326001,
                2147395600, 2147483646};
        for (int n : tricky) {
            check(!Task6Primality.isPrime(n), "composite: " + n);
        }
        check(Task6Primality.isPrime(Integer.MAX_VALUE), "Mersenne prime");
        Random random = new Random(21);
        for (int i = 0; i < 2000; i++) {
            int n = 2 + random.nextInt(Integer.MAX_VALUE - 2);
            check(Task6Primality.isPrime(n)
                    == BigInteger.valueOf(n).isProbablePrime(80), "random: " + n);
        }
        for (int n = 2; n <= 10000; n++) {
            check(TrialDivisionDemo.isPrime(n) == !composite[n], "trial: " + n);
        }
        System.out.println("Java algorithm checks: " + checks + " OK");
    }
}
