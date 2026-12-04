package pr4.exceptions;

import java.util.Scanner;

public final class Task7Rethrow {
    public void getKey(Scanner input) throws EmptyKeyException {
        printDetails(input.nextLine());
    }

    public void printDetails(String key) throws EmptyKeyException {
        try {
            System.out.println(getDetails(key));
        } catch (EmptyKeyException ex) {
            System.out.println("printDetails: исключение передано выше");
            throw ex;
        }
    }

    private String getDetails(String key) throws EmptyKeyException {
        if (key == null || key.isEmpty()) {
            throw new EmptyKeyException("Ключ не должен быть пустым");
        }
        return "data for " + key;
    }

    public static void main(String[] args) throws EmptyKeyException {
        new Task7Rethrow().getKey(new Scanner(System.in));
    }
}
