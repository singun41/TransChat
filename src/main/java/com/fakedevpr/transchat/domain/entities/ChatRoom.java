package com.fakedevpr.transchat.domain.entities;

import com.fakedevpr.transchat.domain.vos.ChatUser;
import com.fakedevpr.transchat.domain.vos.RoomId;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class ChatRoom {
  private final RoomId roomId;
  private final List<ChatUser> participants;


  public ChatRoom(RoomId roomId) {
    this.roomId = roomId;
    this.participants = new ArrayList<>();
  }


  public void addParticipant(ChatUser user) {
    this.participants.add(user);
  }


  public Optional<ChatUser> removeParticipant(String sessionId) {
    Optional<ChatUser> removedUser = participants.stream()
      .filter(user -> user.getSessionId().equals(sessionId))
      .findFirst();
    removedUser.ifPresent(participants::remove);
    return removedUser;
  }


  public Optional<ChatUser> getOtherParticipant(String mySessionId) {
    return participants.stream()
      .filter(user -> !user.getSessionId().equals(mySessionId))
      .findFirst();
  }


  public boolean isFull() {
    return participants.size() >= 4;
  }
}
