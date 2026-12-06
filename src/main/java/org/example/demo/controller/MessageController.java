package org.example.demo.controller;
import org.example.demo.entity.Message;
import org.example.demo.repository.MessageRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.time.LocalDateTime;
@Controller
public class MessageController {
    private final MessageRepository messageRepository;
    public MessageController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }
    @GetMapping("/kapcsolat")
    public String contactForm(Model model) {
        model.addAttribute("message", new Message());
        return "kapcsolat";
    }
    @PostMapping("/kapcsolat")
    public String sendMessage(@ModelAttribute Message message, Model model) {
        message.setSentAt(LocalDateTime.now());
        messageRepository.save(message);
        model.addAttribute("message", message);
        return "kapcsolat_elkuldve";
    }
}
