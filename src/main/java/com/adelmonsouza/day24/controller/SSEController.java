package com.adelmonsouza.day24.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/sse")
public class SSEController {

    private final ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);

    @GetMapping(value = "/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamEvents() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        
        executor.scheduleAtFixedRate(() -> {
            try {
                SseEmitter.SseEventBuilder event = SseEmitter.event()
                    .data(Map.of("message", "Event at " + Instant.now(), "type", "update"));
                emitter.send(event);
            } catch (IOException e) {
                emitter.completeWithError(e);
            }
        }, 0, 2, TimeUnit.SECONDS);
        
        emitter.onCompletion(() -> executor.shutdown());
        return emitter;
    }
}
