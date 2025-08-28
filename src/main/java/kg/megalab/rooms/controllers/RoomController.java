package kg.megalab.rooms.controllers;

import kg.megalab.rooms.models.dto.RoomDto;
import kg.megalab.rooms.services.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/room")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }


    @GetMapping("")
    public ResponseEntity<?> getAllRooms(){
        List<RoomDto> roomDtos = roomService.getRoomDtos();
        if (roomDtos.isEmpty())
            return ResponseEntity.noContent().build();
        else
            return ResponseEntity.ok(roomDtos);
    }
}
