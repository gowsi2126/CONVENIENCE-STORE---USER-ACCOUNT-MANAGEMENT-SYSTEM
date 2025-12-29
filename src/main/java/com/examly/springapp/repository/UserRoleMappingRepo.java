package com.examly.springapp.repository;

import com.examly.springapp.model.UserRoleMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping, Long> {

    List<UserRoleMapping> findByUser_Id(Long userId);

    Optional<UserRoleMapping> findByUser_IdAndRole_Id(Long userId, Long roleId);
}
