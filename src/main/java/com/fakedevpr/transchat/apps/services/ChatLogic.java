package com.fakedevpr.transchat.apps.services;

import com.fakedevpr.transchat.domain.entities.ChatRoom;
import com.fakedevpr.transchat.domain.enums.Language;
import com.fakedevpr.transchat.domain.services.TranslationService;
import com.fakedevpr.transchat.domain.vos.ChatMessage;
import com.fakedevpr.transchat.domain.vos.ChatUser;
import com.fakedevpr.transchat.domain.vos.RoomId;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatLogic {
  private final Executor virtualThreadExecutor;
  private final ChatRoomService chatRoomService;
  private final TranslationService translationService;


  public ChatMessage processMessage(RoomId roomId, String sessionId, String content) {
    ChatRoom room = chatRoomService.getChatRoom(roomId)
      .orElseThrow(() -> new IllegalArgumentException("Chat room not found: " + roomId));

    ChatUser sender = room.getParticipants().stream()
      .filter(user -> user.getSessionId().equals(sessionId))
      .findFirst()
      .orElseThrow(() -> new IllegalArgumentException("User not in room: " + sessionId));

    // 방에 있는 모든 언어를 수집 (중복 제거)
    Set<Language> roomLanguages = room.getParticipants().stream()
      .map(ChatUser::getLanguage)
      .collect(Collectors.toSet());

    log.info("Processing message from {} in room {}: {}", sender.getNickname(), roomId.getValue(), content);

    // 각 언어별로 병렬 번역 (가상 스레드 활용)
    Map<Language, CompletableFuture<String>> translationFutures = roomLanguages.stream()
      .collect(Collectors.toMap(
        targetLang -> targetLang,
        targetLang -> {
          if (targetLang.equals(sender.getLanguage())) {
            // 발신자와 같은 언어는 원문 그대로
            log.info("No translation needed for language {}: {}", targetLang, content);
            return CompletableFuture.completedFuture(content);

          } else {
            // 다른 언어는 비동기 번역
            return CompletableFuture.supplyAsync(() -> {
              String translated = translationService.translate(content, sender.getLanguage(), targetLang);
              log.info("Translated message to {}: {}", targetLang, translated);
              return translated;
            }, virtualThreadExecutor);
          }
        }
      ));

    // 모든 번역 작업이 완료될 때까지 대기
    Map<Language, String> translations = translationFutures.entrySet().stream()
      .collect(Collectors.toMap(
        Map.Entry::getKey,
        entry -> entry.getValue().join()
      ));

    return ChatMessage.builder()
      .senderNickname(sender.getNickname())
      .originalContent(content)
      .translations(translations)
      .timestamp(LocalDateTime.now())
      .build();
  }
}
