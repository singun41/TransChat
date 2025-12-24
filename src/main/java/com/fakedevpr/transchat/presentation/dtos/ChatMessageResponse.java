package com.fakedevpr.transchat.presentation.dtos;

import com.fakedevpr.transchat.domain.enums.Language;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ChatMessageResponse {
  private String senderNickname;
  private String originalContent;
  private Map<Language, String> translations;
  private LocalDateTime timestamp;
}
