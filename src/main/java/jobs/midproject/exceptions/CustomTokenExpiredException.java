package jobs.midproject.exceptions;

public class CustomTokenExpiredException extends RuntimeException {
    public CustomTokenExpiredException(String message) {
        super(message);
    }
}
