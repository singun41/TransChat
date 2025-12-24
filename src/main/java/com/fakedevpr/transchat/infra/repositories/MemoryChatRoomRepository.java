package com.fakedevpr.transchat.infra.repositories;

import com.fakedevpr.transchat.domain.entities.ChatRoom;
import com.fakedevpr.transchat.domain.repositories.ChatRoomRepository;
import com.fakedevpr.transchat.domain.vos.RoomId;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class MemoryChatRoomRepository implements ChatRoomRepository {
  private final Map<RoomId, ChatRoom> storage = new ConcurrentHashMap<>();


  @Override
  public void save(ChatRoom chatRoom) {
    storage.put(chatRoom.getRoomId(), chatRoom);
  }


  @Override
  public Optional<ChatRoom> findById(RoomId roomId) {
    return Optional.ofNullable(storage.get(roomId));
  }


  @Override
  public void deleteById(RoomId roomId) {
    storage.remove(roomId);
  }


  @Override
  public Collection<ChatRoom> findAll() {
    return storage.values();
  }
}
