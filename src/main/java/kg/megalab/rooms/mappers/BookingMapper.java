package kg.megalab.rooms.mappers;

import kg.megalab.rooms.models.Booking;
import kg.megalab.rooms.models.Room;
import kg.megalab.rooms.models.User;
import kg.megalab.rooms.models.dto.BookingCreateDto;
import kg.megalab.rooms.models.dto.BookingDto;
import kg.megalab.rooms.models.enums.BookingStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);

    @Mapping(source = "bookingCreateDto.startTime", target = "startDate")
    @Mapping(source = "bookingCreateDto.endTime", target = "endDate")
    @Mapping(target = "id", ignore = true)
    Booking toBooking(BookingCreateDto bookingCreateDto, User user, Room room, BookingStatus status);

    @Mapping(source = "id", target = "bookingId")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "room.id", target = "roomId")
    BookingDto bookingToBookingDto(Booking booking);


}
