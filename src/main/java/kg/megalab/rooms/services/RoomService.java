package kg.megalab.rooms.services;

import jakarta.validation.constraints.NotNull;
import kg.megalab.rooms.models.Room;
import kg.megalab.rooms.models.dto.RoomDto;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomService {
    List<RoomDto> getRoomDtos();

    List<RoomDto> findAvailableDtosByPeriod(LocalDateTime startDate, LocalDateTime endDate);

    Room findRoomById(@NotNull(message = "Укажите ID аудитории") Long roomId);

    void checkRoomIsAvailable(Long roomId, LocalDateTime startDate, LocalDateTime endDate);

}
