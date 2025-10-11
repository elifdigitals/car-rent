package jobs.midproject.dto.response;

public record AuthResponse(String token, String refreshToken, String role, String email, long expiresIn) {
}


