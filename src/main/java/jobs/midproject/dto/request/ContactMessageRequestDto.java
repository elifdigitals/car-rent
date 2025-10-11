package jobs.midproject.dto.request;

public record ContactMessageRequestDto(
        String fullName, String email, String message
) {
}
