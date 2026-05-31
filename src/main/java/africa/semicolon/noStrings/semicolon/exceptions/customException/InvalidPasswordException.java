package africa.semicolon.noStrings.semicolon.exceptions.customException;

public class InvalidPasswordException extends RuntimeException {
    public InvalidPasswordException(String message) {
        super(message);
    }
}
