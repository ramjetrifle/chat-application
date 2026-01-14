package com.pm.chatservice.service;

import com.pm.chatservice.model.ChatRoom;
import com.pm.chatservice.repository.ChatRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChatRoomService {
    private final ChatRoomRepository chatRoomRepository;

    public ChatRoomService(ChatRoomRepository chatRoomRepository) {
        this.chatRoomRepository = chatRoomRepository;
    }

    public ChatRoom createChatRoom(ChatRoom chatRoom) {
        return chatRoomRepository.save(chatRoom);
    }
    public Optional<ChatRoom> getChatRoomById(Long id) {
        return chatRoomRepository.findById(id);
    }
    public Optional<ChatRoom> getChatRoomByName(String chatRoomName) {
        return chatRoomRepository.findByName(chatRoomName);
    }
    public List<ChatRoom> getAllChatRooms() {
        return chatRoomRepository.findAll();
    }
    public boolean existsByName(String chatRoomName) {
        return chatRoomRepository.existsByName(chatRoomName);
    }
    public void deleteChatRoom(Long id) {
        chatRoomRepository.deleteById(id);
    }
}
