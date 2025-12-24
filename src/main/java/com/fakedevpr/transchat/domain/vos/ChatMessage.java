package com.fakedevpr.transchat.domain.vos;

import com.fakedevpr.transchat.domain.enums.Language;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ChatMessage {
  private final String senderNickname;
  private final String originalContent;
  private final Map<Language, String> translations;
  private final LocalDateTime timestamp;
}
