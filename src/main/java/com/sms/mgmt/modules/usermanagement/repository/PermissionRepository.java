package com.sms.mgmt.modules.usermanagement.repository;

import com.sms.mgmt.modules.usermanagement.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PermissionRepository
        extends JpaRepository < Permission, Long> {

    Optional <Permission> findByPermissionCode(String permissionCode);

    boolean existsByPermissionCode(String permissionCode);

    boolean existsByPermissionNameIgnoreCase(String permissionName);

    List <Permission> findByModuleNameIgnoreCase(String moduleName);

    List<Permission> findByActiveTrue();
}
