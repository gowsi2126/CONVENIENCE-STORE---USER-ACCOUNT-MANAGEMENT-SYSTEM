package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {

    @Autowired
    private AccountStatusLogRepo accountStatusLogRepo;

    @Override
    public AccountStatusLog saveLog(AccountStatusLog log) {
        return accountStatusLogRepo.save(log);
    }

    @Override
    public List<AccountStatusLog> getAllLogs() {
        return accountStatusLogRepo.findAll();
    }

    @Override
    public AccountStatusLog getLogById(Long id) {
        Optional<AccountStatusLog> opt = accountStatusLogRepo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public AccountStatusLog updateLog(Long id, AccountStatusLog log) {
        Optional<AccountStatusLog> opt = accountStatusLogRepo.findById(id);
        if (opt.isEmpty()) {
            return null;
        }
        AccountStatusLog existing = opt.get();
        existing.setUser(log.getUser());
        existing.setOldStatus(log.getOldStatus());
        existing.setNewStatus(log.getNewStatus());
        existing.setChangedAt(log.getChangedAt());
        existing.setChangedBy(log.getChangedBy());
        return accountStatusLogRepo.save(existing);
    }

    @Override
    public void deleteLog(Long id) {
        accountStatusLogRepo.deleteById(id);
    }
}
