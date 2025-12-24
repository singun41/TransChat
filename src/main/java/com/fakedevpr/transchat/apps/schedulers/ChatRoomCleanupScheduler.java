package com.fakedevpr.transchat.apps.schedulers;

import com.fakedevpr.transchat.domain.entities.ChatRoom;
import com.fakedevpr.transchat.domain.repositories.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChatRoomCleanupScheduler {
  private final ChatRoomRepository chatRoomRepository;


  @Scheduled(fixedRate = 600000) // 10분 = 600,000ms
  public void cleanupEmptyRooms() {
    log.info("Starting cleanup of empty chat rooms...");
    
    int deletedCount = 0;
    for (ChatRoom room : chatRoomRepository.findAll()) {
      if (room.getParticipants().isEmpty()) {
        chatRoomRepository.deleteById(room.getRoomId());
        deletedCount++;
        log.info("Deleted empty chat room: {}", room.getRoomId().getValue());
      }
    }
    
    if (deletedCount > 0) {
      log.info("Cleanup completed. Deleted {} empty room(s).", deletedCount);
    } else {
      log.info("Cleanup completed. No empty rooms found.");
    }
  }
}
