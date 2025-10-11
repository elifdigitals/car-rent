package jobs.midproject.service;


import jobs.midproject.enums.Role;

public interface UserService {
    void updateUserRole(String email, Role newRole);
}
