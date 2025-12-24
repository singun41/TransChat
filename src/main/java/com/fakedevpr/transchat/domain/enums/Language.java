package com.fakedevpr.transchat.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Language {
  KOREAN("ko", "한국어"),
  ENGLISH("en", "English"),
  JAPANESE("ja", "日本語"),
  CHINESE("zh", "中國語"),;

  private final String code;
  private final String displayName;
}
