package com.sms.mgmt.modules.systemsettings.controller;

import com.sms.mgmt.common.exception.ResourceNotFoundException;
import com.sms.mgmt.common.response.ApiResponse;
import com.sms.mgmt.modules.systemsettings.dto.SystemSettingRequest;
import com.sms.mgmt.modules.systemsettings.dto.SystemSettingResponse;
import com.sms.mgmt.modules.systemsettings.entity.System_Settings;
import com.sms.mgmt.modules.systemsettings.service.SystemSettingService;
import jakarta.persistence.EntityManager;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/system-settings")
public class SystemSettingsController {

    private final SystemSettingService service;

    public SystemSettingsController(SystemSettingService service) {
        this.service = service;

    }

   @PostMapping
public ResponseEntity < ApiResponse <SystemSettingResponse> > create(
        @Valid @RequestBody SystemSettingRequest request) {

    SystemSettingResponse data = service.create(request);

    ApiResponse<SystemSettingResponse> response = new ApiResponse<>(
            true,
            "System setting created successfully",
            data,
            null
    );

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
}


@GetMapping
public ResponseEntity<ApiResponse< Page <SystemSettingResponse> >> getAll(
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) Boolean active,
        @PageableDefault(
                page = 0,
                size = 10,
                sort = "id",
                direction = Sort.Direction.DESC
        ) Pageable pageable) {

    Page<SystemSettingResponse> response;

    if (active != null) {
        response = service.filter(active, keyword, pageable);
    } else if (keyword != null && !keyword.isBlank()) {
        response = service.search(keyword.trim(), pageable);
    } else {
        response = service.getAll(pageable);
    }

    return ResponseEntity.ok(
            new ApiResponse<>(
                    true,
                    "System settings fetched successfully",
                    response,
                    null
            )
    );
}

   @GetMapping("/{id}")
public ResponseEntity<ApiResponse<SystemSettingResponse>> getById(
        @PathVariable Long id) {

    SystemSettingResponse data = service.getById(id);

    ApiResponse<SystemSettingResponse> response = new ApiResponse<>(
            true,
            "System setting fetched successfully",
            data,
            null
    );

    return ResponseEntity.ok(response);
}

@PutMapping("/{id}")
public ResponseEntity<ApiResponse<SystemSettingResponse>> update(
        @PathVariable Long id,
        @Valid @RequestBody SystemSettingRequest request) {

    SystemSettingResponse data = service.update(id, request);

    ApiResponse<SystemSettingResponse> response = new ApiResponse<>(
            true,
            "System setting updated successfully",
            data,
            null
    );

    return ResponseEntity.ok(response);
}

   @DeleteMapping("/{id}")
public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

    service.delete(id);

    ApiResponse<Void> response = new ApiResponse<>(
            true,
            "System setting deleted successfully",
            null,
            null
    );

    return ResponseEntity.ok(response);
}
@PatchMapping("/{id}/restore")public ResponseEntity<ApiResponse<SystemSettingResponse>> restore(
        @PathVariable Long id) {

    SystemSettingResponse response = service.restore(id);

    return ResponseEntity.ok(
            new ApiResponse<>(
                    true,
                    "System setting restored successfully",
                    response,
                    null
            )
    );
}
}
