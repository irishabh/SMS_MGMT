package com.sms.mgmt.modules.usermanagement.dto;

import com.sms.mgmt.modules.usermanagement.entity.Permission;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class PermissionResponse {

    private Long id;
    private String permissionCode;
    private String permissionName;
    private String moduleName;
    private String description;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PermissionResponse(Permission permission) {
        this.id = permission.getId();
        this.permissionCode = permission.getPermissionCode();
        this.permissionName = permission.getPermissionName();
        this.moduleName = permission.getModuleName();
        this.description = permission.getDescription();
        this.active = permission.getActive();
        this.createdAt = permission.getCreatedAt();
        this.updatedAt = permission.getUpdatedAt();
    }
}