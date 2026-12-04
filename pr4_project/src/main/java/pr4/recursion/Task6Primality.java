package pr4.recursion;

import java.util.Scanner;

/** Детерминированный Миллер — Рабин для положительных значений int. */
public final class Task6Primality {
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2 || n == 7 || n == 61) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        long odd = oddPart(n - 1L);
        return passesBase(2, n, odd)
                && passesBase(7, n, odd)
                && passesBase(61, n, odd);
    }

    private static long oddPart(long value) {
        return value % 2 == 0 ? oddPart(value / 2) : value;
    }

    private static boolean passesBase(long base, int n, long odd) {
        base %= n;
        if (base == 0) {
            return true;
        }
        long value = modPow(base, odd, n);
        if (value == 1 || value == n - 1L) {
            return true;
        }
        return checkSquares(value, odd, n);
    }

    private static boolean checkSquares(long value, long exponent, int n) {
        if (exponent >= (n - 1L) / 2) {
            return false;
        }
        long next = value * value % n;
        if (next == n - 1L) {
            return true;
        }
        if (next == 1) {
            return false;
        }
        return checkSquares(next, exponent * 2, n);
    }

    private static long modPow(long base, long exponent, long modulus) {
        if (exponent == 0) {
            return 1;
        }
        long half = modPow(base, exponent / 2, modulus);
        long result = half * half % modulus;
        return exponent % 2 == 0 ? result : result * base % modulus;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int n = input.nextInt();
            if (n <= 1) {
                throw new IllegalArgumentException("По условию n должно быть больше 1");
            }
            System.out.println(isPrime(n) ? "YES" : "NO");
        } catch (RuntimeException ex) {
            System.err.println("Ошибка ввода: " + ex.getMessage());
            System.exit(1);
        }
    }
}
