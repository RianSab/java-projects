package com.omnilog_engine.repository;

import com.omnilog_engine.model.LogEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogEventRepository extends JpaRepository<LogEvent, Long> {
    // This allows you to save and fetch logs automatically
}