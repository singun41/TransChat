package com.fakedevpr.transchat.domain.vos;

import org.apache.commons.lang3.StringUtils;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public class RoomId {
  private final String value;


  public RoomId(String value) {
    if (StringUtils.isBlank(value)) {
      throw new IllegalArgumentException("Room ID cannot be null or blank");
    }
    if (value.length() != 8) {
      throw new IllegalArgumentException("Room ID must be exactly 8 characters");
    }
    this.value = value;
  }
}
