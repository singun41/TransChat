package com.fakedevpr.transchat.presentation;

import com.fakedevpr.transchat.apps.services.ChatLogic;
import com.fakedevpr.transchat.apps.services.ChatRoomService;
import com.fakedevpr.transchat.domain.vos.ChatMessage;
import com.fakedevpr.transchat.domain.vos.ChatUser;
import com.fakedevpr.transchat.domain.vos.RoomId;
import com.fakedevpr.transchat.presentation.dtos.ChatMessageRequest;
import com.fakedevpr.transchat.presentation.dtos.ChatMessageResponse;
import com.fakedevpr.transchat.presentation.dtos.JoinRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
@RequiredArgsConstructor
public class ChatController {
  private final ChatLogic chatLogic;
  private final ChatRoomService chatRoomService;
  private final SimpMessagingTemplate messagingTemplate;

  // 세션 ID와 방 ID를 매핑하여 연결 종료 시 방에서 제거하기 위함
  private final Map<String, String> sessionRoomMap = new ConcurrentHashMap<>();


  @MessageMapping("/chat/{roomId}/join")
  public void joinRoom(
    @DestinationVariable String roomId,
    @Payload JoinRequest request,
    SimpMessageHeaderAccessor headerAccessor
  ) {
    String sessionId = headerAccessor.getSessionId();
    ChatUser user = ChatUser.builder()
      .sessionId(sessionId)
      .nickname(request.getNickname())
      .language(request.getLanguage())
      .build();

    chatRoomService.joinChatRoom(new RoomId(roomId), user);
    sessionRoomMap.put(sessionId, roomId);

    // 입장 알림 (필요시)
    ChatMessageResponse response = ChatMessageResponse.builder()
      .senderNickname("System")
      .originalContent(request.getNickname() + " joined the room.")
      .build();
    messagingTemplate.convertAndSend("/topic/room/" + roomId, response);
  }


  @MessageMapping("/chat/{roomId}")
  public void handleMessage(
    @DestinationVariable String roomId,
    @Payload ChatMessageRequest request,
    SimpMessageHeaderAccessor headerAccessor
  ) {
    String sessionId = headerAccessor.getSessionId();
    ChatMessage processedMessage = chatLogic.processMessage(new RoomId(roomId), sessionId, request.getContent());

    ChatMessageResponse response = ChatMessageResponse.builder()
      .senderNickname(processedMessage.getSenderNickname())
      .originalContent(processedMessage.getOriginalContent())
      .translations(processedMessage.getTranslations())
      .timestamp(processedMessage.getTimestamp())
      .build();

    messagingTemplate.convertAndSend("/topic/room/" + roomId, response);
  }


  @EventListener
  public void handleDisconnect(SessionDisconnectEvent event) {
    StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
    String sessionId = headerAccessor.getSessionId();
    String roomId = sessionRoomMap.remove(sessionId);

    if (roomId != null) {
      chatRoomService.leaveChatRoom(new RoomId(roomId), sessionId)
        .ifPresent(nickname -> {
          // 퇴장 알림 전송
          ChatMessageResponse response = ChatMessageResponse.builder()
            .senderNickname("System")
            .originalContent(nickname + " left the room.")
            .build();
          messagingTemplate.convertAndSend("/topic/room/" + roomId, response);
        });
    }
  }
}
