package pr4.exceptions;

import java.util.Scanner;

public final class Task8Retry {
    /** Исключение обрабатывается здесь, поэтому throws в getKey отсутствует. */
    public void getKey(Scanner input) {
        Task7Rethrow service = new Task7Rethrow();
        while (input.hasNextLine()) {
            String key = input.nextLine();
            try {
                service.printDetails(key);
                System.out.println("Ключ принят");
                return;
            } catch (EmptyKeyException ex) {
                System.out.println("Ошибка: " + ex.getMessage());
                System.out.println("Повторите ввод:");
            }
        }
        System.out.println("Ввод завершён без корректного ключа");
    }

    public static void main(String[] args) {
        new Task8Retry().getKey(new Scanner(System.in));
    }
}
