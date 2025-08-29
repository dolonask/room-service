package kg.megalab.rooms.services;

import jakarta.validation.Valid;
import kg.megalab.rooms.models.dto.BookingCreateDto;
import kg.megalab.rooms.models.dto.BookingDto;

public interface BookingService {
    BookingDto book(@Valid BookingCreateDto bookingCreateDto);
}
