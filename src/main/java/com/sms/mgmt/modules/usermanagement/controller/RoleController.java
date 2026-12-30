package com.sms.mgmt.modules.usermanagement.controller;

import com.sms.mgmt.common.response.ApiResponse;
import com.sms.mgmt.modules.usermanagement.dto.RoleCreateRequest;
import com.sms.mgmt.modules.usermanagement.dto.RoleResponse;
import com.sms.mgmt.modules.usermanagement.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity < ApiResponse <RoleResponse> > createRole(
            @Valid @RequestBody RoleCreateRequest request) {

        RoleResponse response = roleService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Role created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse< List <RoleResponse> >> getAllRoles() {

        List<RoleResponse> roles = roleService.getAll();

        return ResponseEntity.ok(
                ApiResponse.success("Roles fetched successfully", roles));
    }
}
