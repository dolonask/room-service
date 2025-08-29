package kg.megalab.rooms.services.impl;

import kg.megalab.rooms.exceptions.UserNotFound;
import kg.megalab.rooms.models.User;
import kg.megalab.rooms.repositories.UserRepo;
import kg.megalab.rooms.services.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User findUserById(Long userId) {
        return userRepo.findById(userId).orElseThrow(UserNotFound::new);
    }
}
