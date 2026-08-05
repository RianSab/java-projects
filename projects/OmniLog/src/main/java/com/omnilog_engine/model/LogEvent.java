package com.omnilog_engine.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class LogEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp = LocalDateTime.now();
    
    // Using an Enum restricts values to strictly INFO, WARN, or ERROR
    private LogLevel logLevel;
    
    private String serviceName;
    private String message;

    // Matching Enum defined right inside the class or package
    public enum LogLevel {
        INFO, WARN, ERROR
    }
}
