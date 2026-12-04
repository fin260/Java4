package pr4.recursion;

import java.math.BigInteger;
import java.util.Scanner;

/** Количество k-значных чисел с заданной суммой цифр. */
public final class Task4DigitSumCount {
    public static BigInteger countNumbers(int k, int sum) {
        if (k < 1 || k > 200) {
            throw new IllegalArgumentException("k должно быть от 1 до 200");
        }
        if (sum < 0 || sum > 9 * k) {
            return BigInteger.ZERO;
        }
        BigInteger[][] memo = new BigInteger[k][sum + 1];
        BigInteger total = BigInteger.ZERO;
        for (int first = 1; first <= 9; first++) {
            total = total.add(ways(k - 1, sum - first, memo));
        }
        return total;
    }

    private static BigInteger ways(int places, int sum, BigInteger[][] memo) {
        if (sum < 0 || sum > 9 * places) {
            return BigInteger.ZERO;
        }
        if (places == 0) {
            return sum == 0 ? BigInteger.ONE : BigInteger.ZERO;
        }
        if (memo[places][sum] != null) {
            return memo[places][sum];
        }
        BigInteger total = BigInteger.ZERO;
        for (int digit = 0; digit <= 9; digit++) {
            total = total.add(ways(places - 1, sum - digit, memo));
        }
        memo[places][sum] = total;
        return total;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int k = input.nextInt();
            int sum = input.nextInt();
            System.out.println(countNumbers(k, sum));
        } catch (RuntimeException ex) {
            System.err.println("Ошибка ввода: " + ex.getMessage());
            System.exit(1);
        }
    }
}
