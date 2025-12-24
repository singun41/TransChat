package com.fakedevpr.transchat.presentation.dtos;

import com.fakedevpr.transchat.domain.enums.Language;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JoinRequest {
  private String nickname;
  private Language language;
}
