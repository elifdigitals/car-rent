package jobs.midproject.service;


import jobs.midproject.dto.request.LoginRequest;
import jobs.midproject.dto.request.RegisterRequest;
import jobs.midproject.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest registerRequest);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(String refreshToken);

    void sendResetPasswordToken(String email);

    void resetPassword(String token, String newPassword);
}
