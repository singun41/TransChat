package com.fakedevpr.transchat.apps.services;

import com.fakedevpr.transchat.domain.entities.ChatRoom;
import com.fakedevpr.transchat.domain.repositories.ChatRoomRepository;
import com.fakedevpr.transchat.domain.vos.ChatUser;
import com.fakedevpr.transchat.domain.vos.RoomId;
import com.fakedevpr.transchat.utils.RandomIdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatRoomService {
  private final ChatRoomRepository chatRoomRepository;
  private final RandomIdGenerator idGenerator;


  public RoomId createChatRoom() {
    RoomId roomId = new RoomId(idGenerator.generate());
    ChatRoom chatRoom = new ChatRoom(roomId);
    chatRoomRepository.save(chatRoom);

    log.info("Created new chat room with ID: {}", roomId.getValue());
    return roomId;
  }


  public Optional<ChatRoom> getChatRoom(RoomId roomId) {
    return chatRoomRepository.findById(roomId);
  }


  public void joinChatRoom(RoomId roomId, ChatUser user) {
    chatRoomRepository.findById(roomId).ifPresent(room -> {
      if (!room.isFull()) {
        room.addParticipant(user);
        chatRoomRepository.save(room);
        log.info("User {} joined chat room {}", user.getNickname(), roomId.getValue());

      } else {
        throw new IllegalStateException("Chat room is already full.");
      }
    });
  }


  public Optional<String> leaveChatRoom(RoomId roomId, String sessionId) {
    return chatRoomRepository.findById(roomId).flatMap(room -> {
      Optional<String> nickname = room.removeParticipant(sessionId).map(user -> user.getNickname());
      
      if (room.getParticipants().isEmpty()) {
        chatRoomRepository.deleteById(roomId);
      } else {
        chatRoomRepository.save(room);
      }
      
      return nickname;
    });
  }
}
