package com.sms.mgmt.modules.usermanagement.controller;

import com.sms.mgmt.common.response.ApiResponse;
import com.sms.mgmt.modules.usermanagement.dto.UserCreateRequest;
import com.sms.mgmt.modules.usermanagement.dto.UserResponse;
import com.sms.mgmt.modules.usermanagement.dto.UserUpdateRequest;
import com.sms.mgmt.modules.usermanagement.entity.AccountStatus;
import com.sms.mgmt.modules.usermanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
            @Valid @RequestBody UserCreateRequest request) {

        UserResponse response = userService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserResponse>>> getAllUsers(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) AccountStatus status,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        Page<UserResponse> users;

        if (keyword != null && !keyword.isBlank()) {
            users = userService.search(keyword, pageable);
        } else if (status != null) {
            users = userService.getByStatus(status, pageable);
        } else {
            users = userService.getAll(pageable);
        }

        return ResponseEntity.ok(
                ApiResponse.success("Users fetched successfully", users));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(
            @PathVariable Long id) {

        UserResponse response = userService.getById(id);

        return ResponseEntity.ok(
                ApiResponse.success("User fetched successfully", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {

        UserResponse response = userService.update(id, request);

        return ResponseEntity.ok(
                ApiResponse.success("User updated successfully", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable Long id) {

        userService.delete(id);

        return ResponseEntity.ok(
                ApiResponse.success("User deleted successfully", null));
    }

    @PatchMapping("/{id}/restore")
    public ResponseEntity<ApiResponse<UserResponse>> restoreUser(
            @PathVariable Long id) {

        UserResponse response = userService.restore(id);

        return ResponseEntity.ok(
                ApiResponse.success("User restored successfully", response));
    }

    @GetMapping("/deleted")
    public ResponseEntity <ApiResponse<Page<UserResponse>>> getDeletedUsers(
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        Page<UserResponse> users = userService.getDeletedUsers(pageable);

        return ResponseEntity.ok(
                ApiResponse.success("Deleted users fetched successfully", users));
    }
}


