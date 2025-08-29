package kg.megalab.rooms.services.impl;

import kg.megalab.rooms.exceptions.RoomIsBooked;
import kg.megalab.rooms.exceptions.RoomNotFound;
import kg.megalab.rooms.mappers.RoomMapper;
import kg.megalab.rooms.models.Room;
import kg.megalab.rooms.models.dto.RoomDto;
import kg.megalab.rooms.repositories.RoomRepo;
import kg.megalab.rooms.services.RoomService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepo roomRepo;
    private final RoomMapper roomMapper;

    public RoomServiceImpl(RoomRepo roomRepo) {
        this.roomRepo = roomRepo;
        this.roomMapper = RoomMapper.INSTANCE;
    }

    @Override
    public List<RoomDto> getRoomDtos() {
        List<Room> rooms = roomRepo.findAll(Sort.by("capacity"));
        return roomMapper.roomsToRoomDtos(rooms);
    }

    @Override
    public List<RoomDto> findAvailableDtosByPeriod(LocalDateTime startDate, LocalDateTime endDate) {
        List<Room> rooms = roomRepo.findAvailableRooms(startDate, endDate);
        return roomMapper.roomsToRoomDtos(rooms);
    }

    @Override
    public Room findRoomById(Long roomId) {
        return roomRepo.findById(roomId).orElseThrow(RoomNotFound::new);
    }

    @Override
    public void checkRoomIsAvailable(Long roomId, LocalDateTime startDate, LocalDateTime endDate) {
        Long bookingId = roomRepo.getBookingIdByRoom(roomId, startDate, endDate);
        if (bookingId != null)
            throw new RoomIsBooked();
    }
}
