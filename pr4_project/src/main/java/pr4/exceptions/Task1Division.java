package pr4.exceptions;

public final class Task1Division {
    public void exceptionDemoRaw() {
        System.out.println(2 / 0);
    }

    public void exceptionDemo() {
        try {
            new Task1Division().exceptionDemoRaw();
        } catch (ArithmeticException ex) {
            System.out.println("Attempted division by zero");
        }
        System.out.println("После обработки программа продолжается");
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("raw-int")) {
            new Task1Division().exceptionDemoRaw();
        } else if (args.length > 0 && args[0].equals("raw-double")) {
            System.out.println(2.0 / 0.0);
        } else {
            new Task1Division().exceptionDemo();
        }
    }
}
