package com.sms.mgmt.modules.usermanagement.repository;

import com.sms.mgmt.modules.usermanagement.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository < Role, Long> {

    Optional <Role> findByRoleCode(String roleCode);

    boolean existsByRoleCode(String roleCode);

    boolean existsByRoleNameIgnoreCase(String roleName);
}
