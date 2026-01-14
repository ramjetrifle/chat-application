package com.pm.messagehistoryservice.service;

import com.pm.messagehistoryservice.model.Message;
import com.pm.messagehistoryservice.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {
    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message saveMessage(Message message) {
        return messageRepository.save(message);
    }
    public List<Message> getMessagesByChatRoom(Long chatRoomId) {
        return messageRepository.findByChatRoomIdOrderByTimestampAsc(chatRoomId);
    }
    public List<Message> getMessagesBySender(Long senderId) {
        return messageRepository.findByChatRoomIdOrderByTimestampAsc(senderId);
    }
    public List<Message> getMessagesInTimeRange(Long chatRoomId, LocalDateTime start, LocalDateTime end) {
        return messageRepository.findByChatRoomIdAndTimestampBetween(chatRoomId, start, end);
    }
    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }
    public void deleteMessagesByChatRoom(Long chatRoomId) {
        messageRepository.deleteById(chatRoomId);
    }
}
