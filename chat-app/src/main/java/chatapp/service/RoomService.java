package chatapp.service;

import chatapp.entities.Message;
import chatapp.entities.Room;
import chatapp.repoitory.RoomRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepo roomRepo;



    public ResponseEntity<?> createRoom( String roomId){
        if (roomRepo.findByRoomId(roomId) != null) {
            return ResponseEntity.badRequest().body("Already room exist");
        }else {
            Room room = new Room();
            room.setId(roomId);
            roomRepo.save(room);
            return ResponseEntity.ok().body(room + " room created successfully ");
        }
    }

    public ResponseEntity<?> getRoom(String id){
        if (roomRepo.findByRoomId(id) == null) {
            return ResponseEntity.badRequest().body("Room not there");
        }
        Room byRoom = roomRepo.findByRoomId(id);
        return ResponseEntity.ok(byRoom);
    }

    public ResponseEntity<List<Message>> getRoomMessage(String id){
        if (roomRepo.findByRoomId(id) == null) {
            return ResponseEntity.badRequest().build();
        }
        Room byRoom = roomRepo.findByRoomId(id);
        return ResponseEntity.ok( byRoom.getMessages());
    }
}
