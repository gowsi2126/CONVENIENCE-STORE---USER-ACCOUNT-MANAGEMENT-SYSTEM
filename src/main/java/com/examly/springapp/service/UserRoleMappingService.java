package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;

import java.util.List;

public interface UserRoleMappingService {

    UserRoleMapping saveMapping(UserRoleMapping mapping);

    List<UserRoleMapping> getAllMappings();

    UserRoleMapping getMappingById(Long id);

    UserRoleMapping updateMapping(Long id, UserRoleMapping mapping);

    void deleteMapping(Long id);

    List<UserRoleMapping> getMappingsByUserId(Long userId);

    UserRoleMapping getByUserAndRole(Long userId, Long roleId);
}
