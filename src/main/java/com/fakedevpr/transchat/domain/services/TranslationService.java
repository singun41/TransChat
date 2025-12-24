package com.fakedevpr.transchat.domain.services;

import com.fakedevpr.transchat.domain.enums.Language;

public interface TranslationService {
  String translate(String text, Language sourceLang, Language targetLang);
}
