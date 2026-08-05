package com.omnilog_engine.controller;

import com.omnilog_engine.model.LogEvent;
import com.omnilog_engine.repository.LogEventRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    private final LogEventRepository repository;

    public LogController(LogEventRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public LogEvent createLog(@RequestBody LogEvent logEvent) {
        return repository.save(logEvent);
    }

    @GetMapping
    public List<LogEvent> getAllLogs() {
        return repository.findAll();
    }
}