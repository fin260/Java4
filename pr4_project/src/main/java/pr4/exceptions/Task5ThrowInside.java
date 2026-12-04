package pr4.exceptions;

public final class Task5ThrowInside {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("data for " + key);
        } catch (NullPointerException ex) {
            System.out.println("Перехвачено внутри: " + ex.getMessage());
        }
    }

    public void getDetailsRaw(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("data for " + key);
    }

    public static void main(String[] args) {
        Task5ThrowInside demo = new Task5ThrowInside();
        if (args.length > 0 && args[0].equals("raw")) {
            demo.getDetailsRaw(null);
            return;
        }
        demo.getDetails(null);
        demo.getDetails("student");
    }
}
