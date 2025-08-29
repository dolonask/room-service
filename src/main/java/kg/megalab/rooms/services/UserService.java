package kg.megalab.rooms.services;

import jakarta.validation.constraints.NotNull;
import kg.megalab.rooms.models.User;

public interface UserService {
    User findUserById(@NotNull(message = "Укажите ID сотрудника") Long userId);
}
