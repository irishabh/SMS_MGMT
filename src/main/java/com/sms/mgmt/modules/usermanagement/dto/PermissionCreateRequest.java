package com.sms.mgmt.modules.usermanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PermissionCreateRequest {

    @NotBlank( message = "Permission code is required" )
    @Size( max = 100, message = "Permission code cannot exceed 100 characters" )
    private String permissionCode;

    @NotBlank( message = "Permission name is required" )
    @Size( max = 150, message = "Permission name cannot exceed 150 characters" )
    private String permissionName;

    @NotBlank( message = "Module name is required" )
    @Size( max = 100, message = "Module name cannot exceed 100 characters" )
    private String moduleName;

    @Size( max = 500, message = "Description cannot exceed 500 characters" )
    private String description;
}
