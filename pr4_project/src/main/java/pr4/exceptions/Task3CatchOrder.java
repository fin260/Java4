package pr4.exceptions;

import java.util.Scanner;

public final class Task3CatchOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(Task2InputExceptions.calculate(input.next()));
        } catch (NumberFormatException ex) {
            System.out.println("Частный обработчик: NumberFormatException");
        } catch (ArithmeticException ex) {
            System.out.println("Частный обработчик: ArithmeticException");
        } catch (Exception ex) {
            System.out.println("Общий обработчик: " + ex.getClass().getSimpleName());
        }
    }
}
