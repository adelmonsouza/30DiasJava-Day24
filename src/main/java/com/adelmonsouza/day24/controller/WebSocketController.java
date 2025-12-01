package com.adelmonsouza.day24.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.Instant;
import java.util.Map;

@Controller
public class WebSocketController {

    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public Map<String, Object> handleMessage(Map<String, String> message) {
        return Map.of(
            "content", message.get("content"),
            "timestamp", Instant.now().toString(),
            "user", message.getOrDefault("user", "anonymous")
        );
    }
}
