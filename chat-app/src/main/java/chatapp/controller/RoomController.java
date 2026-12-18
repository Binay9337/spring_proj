package chatapp.controller;

import chatapp.entities.Room;
import chatapp.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;


//    create rooms

    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String roomId) {
        return roomService.createRoom(roomId);
    }


//    get rooms
@GetMapping("/{id}")
public ResponseEntity<?> getRoom(@PathVariable String id) {
    return roomService.getRoom(id);
}


//    get room's message

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomMessages(@PathVariable String id) {
        return roomService.getRoomMessage(id);
    }
}
