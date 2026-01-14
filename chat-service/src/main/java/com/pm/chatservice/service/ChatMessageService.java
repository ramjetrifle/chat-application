package com.pm.chatservice.service;

import com.pm.chatservice.model.ChatMessage;
import com.pm.chatservice.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatMessageService {
    private final ChatMessageRepository chatMessageRepository;

    public ChatMessageService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    public ChatMessage saveMessage(ChatMessage chatMessage) {
        return chatMessageRepository.save(chatMessage);
    }
    public List<ChatMessage> getMessageByChatRoom(Long chatRoomId) {
        return chatMessageRepository.findByChatRoomIdOrderByTimestampAsc(chatRoomId);
    }
    public List<ChatMessage> getMessageBySender(Long senderId) {
        return chatMessageRepository.findBySenderId(senderId);
    }
}
