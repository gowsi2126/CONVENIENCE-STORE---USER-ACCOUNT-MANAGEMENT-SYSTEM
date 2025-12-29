package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;

import java.util.List;

public interface AccountStatusLogService {

    AccountStatusLog saveLog(AccountStatusLog log);

    List<AccountStatusLog> getAllLogs();

    AccountStatusLog getLogById(Long id);

    AccountStatusLog updateLog(Long id, AccountStatusLog log);

    void deleteLog(Long id);
}
