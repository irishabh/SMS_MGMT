package com.sms.mgmt.modules.usermanagement.service;

import com.sms.mgmt.common.exception.DuplicateResourceException;
import com.sms.mgmt.modules.usermanagement.dto.RoleCreateRequest;
import com.sms.mgmt.modules.usermanagement.dto.RoleResponse;
import com.sms.mgmt.modules.usermanagement.entity.Role;
import com.sms.mgmt.modules.usermanagement.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Transactional
    public RoleResponse create(RoleCreateRequest request) {

        String roleCode = request.getRoleCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        String roleName = request.getRoleName().trim();

        if (roleRepository.existsByRoleCode(roleCode)) {
            throw new DuplicateResourceException(
                    "Role code already exists: " + roleCode);
        }

        if (roleRepository.existsByRoleNameIgnoreCase(roleName)) {
            throw new DuplicateResourceException(
                    "Role name already exists: " + roleName);
        }

        Role role = new Role();

        role.setRoleCode(roleCode);
        role.setRoleName(roleName);
        role.setDescription(request.getDescription());
        role.setSystemRole(false);
        role.setActive(true);

        Role savedRole = roleRepository.save(role);

        return new RoleResponse(savedRole);
    }

    @Transactional(readOnly = true)
    public List < RoleResponse > getAll() {

        return roleRepository.findAll()
                .stream()
                .map(RoleResponse::new)
                .toList();
    }
}
