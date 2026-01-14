package com.pm.messagehistoryservice.repository;

import com.pm.messagehistoryservice.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message,Long> {
    List<Message> findByChatRoomIdOrderByTimestampAsc(Long chatRoomId);
    List<Message> findBySenderIdOrderByTimestampDesc(Long senderId);
    List<Message> findByChatRoomIdAndTimestampBetween(Long chatRoomId, LocalDateTime start, LocalDateTime end);
}
