package com.neusoft.assignmentpro.controller;

import com.neusoft.assignmentpro.dto.ChatRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final OllamaChatModel ollamaChatModel;

    // Constructor injection (no @Autowired needed)
    public ChatController(OllamaChatModel ollamaChatModel) {
        this.ollamaChatModel = ollamaChatModel;
    }

    @PostMapping
    public String chat(@RequestBody ChatRequest request) {
        Prompt prompt = new Prompt(new UserMessage(request.getInput()));
        var response = ollamaChatModel.call(prompt);
        return response.getResult().getOutput().getText(); // 👈 See note below!
    }
}