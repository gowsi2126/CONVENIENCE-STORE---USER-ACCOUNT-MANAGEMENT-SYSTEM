package com.examly.springapp.controller;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class AccountStatusLogController {

    @Autowired
    private AccountStatusLogService accountStatusLogService;

    // Create Account Status Log
    @PostMapping
    public ResponseEntity<AccountStatusLog> createLog(@RequestBody AccountStatusLog log) {
        AccountStatusLog saved = accountStatusLogService.saveLog(log);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get all logs
    @GetMapping
    public ResponseEntity<List<AccountStatusLog>> getAllLogs() {
        List<AccountStatusLog> logs = accountStatusLogService.getAllLogs();
        return ResponseEntity.ok(logs);
    }

    // Get log by ID
    @GetMapping("/{id}")
    public ResponseEntity<AccountStatusLog> getLogById(@PathVariable Long id) {
        AccountStatusLog log = accountStatusLogService.getLogById(id);
        if (log == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(log);
    }

    // Update log
    @PutMapping("/{id}")
    public ResponseEntity<AccountStatusLog> updateLog(@PathVariable Long id,
                                                      @RequestBody AccountStatusLog logRequest) {
        AccountStatusLog updated = accountStatusLogService.updateLog(id, logRequest);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Delete log
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id) {
        accountStatusLogService.deleteLog(id);
        return ResponseEntity.noContent().build();
    }
}
