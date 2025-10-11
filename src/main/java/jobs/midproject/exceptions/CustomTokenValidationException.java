package jobs.midproject.exceptions;

public class CustomTokenValidationException extends RuntimeException {
    public CustomTokenValidationException(String message) {
        super(message);
    }
}
