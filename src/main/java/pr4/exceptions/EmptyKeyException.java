package pr4.exceptions;

/** Проверяемое исключение для недопустимого ключа. */
public final class EmptyKeyException extends Exception {
    public EmptyKeyException(String message) {
        super(message);
    }
}
