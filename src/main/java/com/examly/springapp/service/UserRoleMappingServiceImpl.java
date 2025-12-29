package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping saveMapping(UserRoleMapping mapping) {
        return userRoleMappingRepo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAllMappings() {
        return userRoleMappingRepo.findAll();
    }

    @Override
    public UserRoleMapping getMappingById(Long id) {
        Optional<UserRoleMapping> opt = userRoleMappingRepo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public UserRoleMapping updateMapping(Long id, UserRoleMapping mapping) {
        Optional<UserRoleMapping> opt = userRoleMappingRepo.findById(id);
        if (opt.isEmpty()) {
            return null;
        }
        UserRoleMapping existing = opt.get();
        existing.setUser(mapping.getUser());
        existing.setRole(mapping.getRole());
        return userRoleMappingRepo.save(existing);
    }

    @Override
    public void deleteMapping(Long id) {
        userRoleMappingRepo.deleteById(id);
    }

    @Override
    public List<UserRoleMapping> getMappingsByUserId(Long userId) {
        return userRoleMappingRepo.findByUser_Id(userId);
    }

    @Override
    public UserRoleMapping getByUserAndRole(Long userId, Long roleId) {
        return userRoleMappingRepo.findByUser_IdAndRole_Id(userId, roleId).orElse(null);
    }
}
