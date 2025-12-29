package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Role saveRole(Role role) {
        return roleRepo.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepo.findAll();
    }

    @Override
    public Role getRoleById(Long id) {
        Optional<Role> opt = roleRepo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public Role updateRole(Long id, Role role) {
        Optional<Role> opt = roleRepo.findById(id);
        if (opt.isEmpty()) {
            return null;
        }
        Role existing = opt.get();
        existing.setRoleName(role.getRoleName());
        return roleRepo.save(existing);
    }

    @Override
    public void deleteRole(Long id) {
        roleRepo.deleteById(id);
    }

    @Override
    public Page<Role> getRolesPage(Pageable pageable) {
        return roleRepo.findAll(pageable);
    }
}
