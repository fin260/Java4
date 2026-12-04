package pr4.exceptions;

public final class Task6CallerHandles {
    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public void printMessage(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException ex) {
            System.out.println("Обработка вызывающим методом: " + ex.getMessage());
        }
    }

    public void printMessageRaw(String key) {
        System.out.println(getDetails(key));
    }

    public static void main(String[] args) {
        Task6CallerHandles demo = new Task6CallerHandles();
        if (args.length > 0 && args[0].equals("raw")) {
            demo.printMessageRaw(null);
            return;
        }
        demo.printMessage("student");
        demo.printMessage(null);
    }
}
