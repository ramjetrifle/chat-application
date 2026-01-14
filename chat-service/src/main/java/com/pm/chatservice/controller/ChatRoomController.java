package com.pm.chatservice.controller;

import com.pm.chatservice.model.ChatMessage;
import com.pm.chatservice.model.ChatRoom;
import com.pm.chatservice.service.ChatMessageService;
import com.pm.chatservice.service.ChatRoomService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/chat/rooms")
public class ChatRoomController {
    private final ChatRoomService chatRoomService;
    private final ChatMessageService chatMessageService;
    private final RestTemplate restTemplate;

    public ChatRoomController(ChatRoomService chatRoomService,
                              ChatMessageService chatMessageService,
                              RestTemplate restTemplate) {
        this.chatRoomService = chatRoomService;
        this.chatMessageService = chatMessageService;
        this.restTemplate = restTemplate;
    }

    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody ChatRoom chatRoom) {
        if (chatRoomService.existsByName(chatRoom.getName())) {
            return ResponseEntity.badRequest().body("Chat room already exists");
        }
        ChatRoom created = chatRoomService.createChatRoom(chatRoom);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<?> getAllChatRooms() {
        return ResponseEntity.ok(chatRoomService.getAllChatRooms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getChatRoomById(@PathVariable Long id) {
        return chatRoomService.getChatRoomById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/messages")
    public ResponseEntity<?> sendMessage(@PathVariable Long id,
                                         @RequestBody ChatMessage message,
                                         HttpServletRequest request) {
        message.setChatRoomId(id);
        ChatMessage saved = chatMessageService.saveMessage(message);

        try {
            String messageHistoryUrl = "http://localhost:8080/message-history-service/api/messages";
            String authHeader = request.getHeader("Authorization");

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }

            ChatMessage messageForHistory = new ChatMessage();
            messageForHistory.setChatRoomId(saved.getChatRoomId());
            messageForHistory.setSenderId(saved.getSenderId());
            messageForHistory.setSenderUsername(saved.getSenderUsername());
            messageForHistory.setContent(saved.getContent());
            messageForHistory.setType(saved.getType());

            HttpEntity<ChatMessage> requestEntity = new HttpEntity<>(messageForHistory, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(
                    messageHistoryUrl,
                    requestEntity,
                    String.class
            );

            System.out.println("Message History Service response: " + response.getStatusCode());
        } catch (Exception e) {
            System.err.println("Failed to save to message history: " + e.getMessage());
            e.printStackTrace();
        }

        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}/messages")
    public ResponseEntity<?> getRoomMessages(@PathVariable Long id) {
        return ResponseEntity.ok(chatMessageService.getMessageByChatRoom(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChatRoom(@PathVariable Long id) {
        chatRoomService.deleteChatRoom(id);
        return ResponseEntity.noContent().build();
    }
}