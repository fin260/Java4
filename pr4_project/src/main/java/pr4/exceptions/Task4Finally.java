package pr4.exceptions;

import java.util.Scanner;

public final class Task4Finally {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(Task2InputExceptions.calculate(input.next()));
        } catch (NumberFormatException ex) {
            System.out.println("NumberFormatException: требуется целое число");
        } catch (ArithmeticException ex) {
            System.out.println("ArithmeticException: деление на ноль");
        } finally {
            System.out.println("finally: завершение попытки ввода");
        }
        System.out.println("После try-catch-finally");
    }
}
