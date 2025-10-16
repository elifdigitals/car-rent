package jobs.midproject.service;


import jobs.midproject.enums.Role;
import jobs.midproject.enums.UserStatus;

public interface UserService {
    void updateUserRole(String email, Role newRole);
    void updateUserStatus(String email, UserStatus newStatus);
}
