package com.fakedevpr.transchat.domain.vos;

import com.fakedevpr.transchat.domain.enums.Language;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ChatUser {
  private final String sessionId;
  private final String nickname;
  private final Language language;
}
