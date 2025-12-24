package com.fakedevpr.transchat.presentation;

import com.fakedevpr.transchat.apps.services.ChatRoomService;
import com.fakedevpr.transchat.domain.enums.Language;
import com.fakedevpr.transchat.domain.vos.RoomId;
import lombok.RequiredArgsConstructor;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class ViewController {
  private final ChatRoomService chatRoomService;

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("languages", Language.values());
    return "index";
  }

  @PostMapping("/create")
  public String createRoom() {
    RoomId roomId = chatRoomService.createChatRoom();
    return "redirect:/chat/" + roomId.getValue();
  }

  @GetMapping("/chat/{roomId}")
  public String chatRoom(@PathVariable String roomId, Model model) {
    return chatRoomService.getChatRoom(new RoomId(roomId))
      .map(room -> {
        model.addAttribute("roomId", roomId);
        model.addAttribute("languages", Language.values());
        model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
        return "chat";
      })
      .orElse("redirect:/");
  }
}
