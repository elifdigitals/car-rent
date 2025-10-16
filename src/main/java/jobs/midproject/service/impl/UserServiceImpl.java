package jobs.midproject.service.impl;

import jakarta.persistence.EntityNotFoundException;
import jobs.midproject.enums.Role;
import jobs.midproject.enums.UserStatus;
import jobs.midproject.repository.UserRepository;
import jobs.midproject.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import jobs.midproject.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public void updateUserRole(String email, Role newRole) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        user.setRole(newRole);
        userRepository.save(user);
    }
    public void updateUserStatus(String email, UserStatus userStatus) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        user.setStatus(userStatus);
        userRepository.save(user);
    }
    public User getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        return user;
    }
    public List<User> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users;
    }
}
