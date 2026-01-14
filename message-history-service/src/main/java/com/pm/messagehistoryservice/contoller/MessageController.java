package com.pm.messagehistoryservice.contoller;

import com.pm.messagehistoryservice.model.Message;
import com.pm.messagehistoryservice.service.MessageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<Message> saveMessage(@RequestBody Message message) {
        return ResponseEntity.ok(messageService.saveMessage(message));
    }
    @GetMapping("/room/{chatRoomId}")
    public ResponseEntity<List<Message>> getMessagesByChatRoom(@PathVariable Long chatRoomId) {
        return ResponseEntity.status(HttpStatus.OK).body(messageService.getMessagesByChatRoom(chatRoomId));
    }
    @GetMapping("/sender/{senderId}")
    public ResponseEntity<List<Message>> getMessagesBySender(@PathVariable Long senderId) {
        return ResponseEntity.status(HttpStatus.OK).body(messageService.getMessagesBySender(senderId));
    }
    @GetMapping("/room/{chatRoomId}/range")
    public ResponseEntity<List<Message>> getMessagesInTimeRange(
            @PathVariable Long chatRoomId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);

        return ResponseEntity.ok(messageService.getMessagesInTimeRange(chatRoomId, start, end));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/room/{chatRoomId}")
    public ResponseEntity<Void> deleteMessageRoom(@PathVariable Long chatRoomId) {
        messageService.deleteMessage(chatRoomId);
        return ResponseEntity.noContent().build();
    }

}
