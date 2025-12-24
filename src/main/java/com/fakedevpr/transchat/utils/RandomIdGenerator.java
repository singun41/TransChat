package com.fakedevpr.transchat.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Component;

@Component
public class RandomIdGenerator {
  private static final int ID_LENGTH = 8;

  public String generate() {
    return RandomStringUtils.secure().nextAlphanumeric(ID_LENGTH).toUpperCase();
  }
}
