package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;

import java.util.List;

public interface UserAccountService {

    UserAccount saveUser(UserAccount userAccount);

    List<UserAccount> getAllUsers();

    UserAccount getUserById(Long id);

    UserAccount updateUser(Long id, UserAccount userAccount);

    void deleteUser(Long id);
}
