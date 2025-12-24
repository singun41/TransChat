package com.fakedevpr.transchat.domain.repositories;

import com.fakedevpr.transchat.domain.entities.ChatRoom;
import com.fakedevpr.transchat.domain.vos.RoomId;

import java.util.Collection;
import java.util.Optional;

public interface ChatRoomRepository {
  void save(ChatRoom chatRoom);
  Optional<ChatRoom> findById(RoomId roomId);
  void deleteById(RoomId roomId);
  Collection<ChatRoom> findAll();
}
