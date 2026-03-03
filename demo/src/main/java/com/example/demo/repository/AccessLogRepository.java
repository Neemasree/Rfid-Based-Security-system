package com.example.demo.repository;

import com.example.demo.model.AccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccessLogRepository extends JpaRepository<AccessLog, Long> {
    // New method for searching logs
    List<AccessLog> findByUidContainingIgnoreCaseOrUserUsernameContainingIgnoreCase(String uid, String username);
}