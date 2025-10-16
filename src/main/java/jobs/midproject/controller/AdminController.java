package jobs.midproject.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jobs.midproject.enums.Role;
import jobs.midproject.enums.UserStatus;
import jobs.midproject.model.User;
import jobs.midproject.service.UserService;
import jobs.midproject.service.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;
    private final UserServiceImpl userServiceImpl;

    @Operation(
            summary = "Обновить роль пользователя",
            description = "Позволяет администратору изменить роль пользователя по его email. Доступно только ADMIN."
    )
    @PutMapping("/users/{email}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateUserRole(
            @PathVariable @Parameter(description = "Email пользователя") String email,
            @RequestParam @Parameter(description = "Новая роль (например, OWNER, CLIENT, ADMIN)") String newRole) {

        userService.updateUserRole(email, Role.valueOf(newRole.toUpperCase())); // Конвертируем в enum
        return ResponseEntity.ok("User role updated to " + newRole);
    }

    @PutMapping("/users/{email}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateUserStatus(
            @PathVariable @Parameter(description = "Email пользователя") String email,
            @RequestParam @Parameter(description = "Новая статус (например, ACTIVE, INACTIVE)") String status) {

        userService.updateUserStatus(email, UserStatus.valueOf(status.toUpperCase())); // Конвертируем в enum
        return ResponseEntity.ok("User status updated to " + status);
    }

    @Operation(
            summary = "Проверить текущие роли пользователя",
            description = "Возвращает список ролей текущего аутентифицированного пользователя."
    )
    @GetMapping("/check-role")
    public ResponseEntity<String> checkRole(Authentication authentication) {
        return ResponseEntity.ok("Current roles: " + authentication.getAuthorities());
    }

    @Operation(
            summary = "Проверить текущие роли другого пользователя",
            description = "Возвращает список ролей текущего аутентифицированного пользователя."
    )
    @GetMapping("/{email}/check-role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> checkUserRole( @PathVariable @Parameter(description = "Email пользователя") String email) {
        User user = userServiceImpl.getUserByEmail(email);
        return ResponseEntity.ok("Current roles: " + user.getRole());
    }
    @GetMapping("/getAllUsers")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> getAll() {
        List<User> users = userServiceImpl.getAllUsers();
        return ResponseEntity.ok("Current users: " + users);
    }
}
