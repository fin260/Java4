package pr4.recursion;

/** Простой вариант по подсказке методички: время и стек O(sqrt(n)). */
public final class TrialDivisionDemo {
    public static boolean isPrime(int n) {
        if (n < 2 || n > 10_000) {
            throw new IllegalArgumentException("Учебный перебор рассчитан на 2..10000");
        }
        return testDivisor(n, 2);
    }

    private static boolean testDivisor(int n, int divisor) {
        if (divisor > n / divisor) {
            return true;
        }
        if (n % divisor == 0) {
            return false;
        }
        return testDivisor(n, divisor + 1);
    }

    public static void main(String[] args) {
        System.out.println(isPrime(97) ? "YES" : "NO");
        System.out.println(isPrime(100) ? "YES" : "NO");
    }
}
