package com.sms.mgmt.modules.usermanagement.dto;

import com.sms.mgmt.modules.usermanagement.entity.Role;
import lombok.*;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RoleResponse {

    private Long id;
    private String roleCode;
    private String roleName;
    private String description;
    private Boolean systemRole;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RoleResponse(Role role) {
        this.id = role.getId();
        this.roleCode = role.getRoleCode();
        this.roleName = role.getRoleName();
        this.description = role.getDescription();
        this.systemRole = role.getSystemRole();
        this.active = role.getActive();
        this.createdAt = role.getCreatedAt();
        this.updatedAt = role.getUpdatedAt();
    }
}
