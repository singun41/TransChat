package com.fakedevpr.transchat.infra.apis;

import com.fakedevpr.transchat.domain.enums.Language;
import com.fakedevpr.transchat.domain.services.TranslationService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OllamaTranslationService implements TranslationService {
  private final ChatModel chatModel;


  @Override
  public String translate(String text, Language sourceLang, Language targetLang) {
    if (sourceLang == targetLang) {
      return text;
    }

    String promptMessage = """
      Translate the following text from %s to %s.
      Provide only the translated text without any explanations or additional comments.
      
      Text: %s
      """.formatted(
      sourceLang.getDisplayName(),
      targetLang.getDisplayName(),
      text
    );

    return chatModel.call(new Prompt(promptMessage))
      .getResult()
      .getOutput()
      .getText()
      .trim();
  }
}
