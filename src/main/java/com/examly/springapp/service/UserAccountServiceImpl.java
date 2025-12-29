package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountRepo userAccountRepo;

    @Override
    public UserAccount saveUser(UserAccount userAccount) {
        return userAccountRepo.save(userAccount);
    }

    @Override
    public List<UserAccount> getAllUsers() {
        return userAccountRepo.findAll();
    }

    @Override
    public UserAccount getUserById(Long id) {
        Optional<UserAccount> opt = userAccountRepo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public UserAccount updateUser(Long id, UserAccount userAccount) {
        Optional<UserAccount> opt = userAccountRepo.findById(id);
        if (opt.isEmpty()) {
            return null;
        }
        UserAccount existing = opt.get();
        existing.setUsername(userAccount.getUsername());
        existing.setPasswordHash(userAccount.getPasswordHash());
        existing.setEmail(userAccount.getEmail());
        existing.setPhone(userAccount.getPhone());
        existing.setStatus(userAccount.getStatus());
        return userAccountRepo.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        userAccountRepo.deleteById(id);
    }
}
