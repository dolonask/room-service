package kg.megalab.rooms.services.impl;

import kg.megalab.rooms.mappers.BookingMapper;
import kg.megalab.rooms.models.Booking;
import kg.megalab.rooms.models.Room;
import kg.megalab.rooms.models.User;
import kg.megalab.rooms.models.dto.BookingCreateDto;
import kg.megalab.rooms.models.dto.BookingDto;
import kg.megalab.rooms.models.enums.BookingStatus;
import kg.megalab.rooms.repositories.BookingRepo;
import kg.megalab.rooms.services.BookingService;
import kg.megalab.rooms.services.RoomService;
import kg.megalab.rooms.services.UserService;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepo bookingRepo;
    private final UserService userService;
    private final RoomService roomService;
    private final BookingMapper bookingMapper;

    public BookingServiceImpl(BookingRepo bookingRepo, UserService userService, RoomService roomService) {
        this.bookingRepo = bookingRepo;
        this.userService = userService;
        this.roomService = roomService;
        this.bookingMapper = BookingMapper.INSTANCE;
    }


    @Override
    public BookingDto book(BookingCreateDto bookingCreateDto) {

        roomService.checkRoomIsAvailable(bookingCreateDto.roomId(), bookingCreateDto.startTime().plusSeconds(1), bookingCreateDto.endTime());

        User user = userService.findUserById(bookingCreateDto.userId());
        Room room = roomService.findRoomById(bookingCreateDto.roomId());

        Booking booking = bookingMapper.toBooking(bookingCreateDto, user, room, BookingStatus.ACTIVE);
        booking = bookingRepo.save(booking);

        return bookingMapper.bookingToBookingDto(booking);
    }
}
