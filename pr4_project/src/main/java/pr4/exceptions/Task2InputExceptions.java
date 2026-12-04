package pr4.exceptions;

import java.util.Scanner;

public final class Task2InputExceptions {
    public static int calculate(String text) {
        int value = Integer.parseInt(text);
        return 2 / value;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.next();
        if (args.length > 0 && args[0].equals("raw")) {
            System.out.println(calculate(text));
            return;
        }
        try {
            System.out.println(calculate(text));
        } catch (NumberFormatException ex) {
            System.out.println("NumberFormatException: требуется целое число");
        } catch (ArithmeticException ex) {
            System.out.println("ArithmeticException: деление на ноль");
        }
    }
}
