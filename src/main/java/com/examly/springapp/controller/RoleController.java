package com.examly.springapp.controller;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // Create Role
    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody(required = false) Role role) {
        if (role == null || role.getRoleName() == null || role.getRoleName().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Role saved = roleService.saveRole(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get all Roles
    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        List<Role> roles = roleService.getAllRoles();
        return ResponseEntity.ok(roles);
    }

    // Get Role by ID
    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
        Role role = roleService.getRoleById(id);
        if (role == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(role);
    }

    // Update Role
    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id,
                                           @RequestBody Role roleRequest) {
        Role updated = roleService.updateRole(id, roleRequest);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Delete Role
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }

    // Pagination endpoint for tests: /api/roles/page/{page}/{size}
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Role>> getRolesPage(@PathVariable int page,
                                                   @PathVariable int size) {
        Page<Role> rolePage = roleService.getRolesPage(PageRequest.of(page, size));
        return ResponseEntity.ok(rolePage);
    }
}
