package com.sms.mgmt.modules.systemsettings.service;

import com.sms.mgmt.common.exception.DuplicateResourceException;
import com.sms.mgmt.common.exception.ResourceNotFoundException;
import com.sms.mgmt.modules.systemsettings.dto.SystemSettingRequest;
import com.sms.mgmt.modules.systemsettings.dto.SystemSettingResponse;
import com.sms.mgmt.modules.systemsettings.entity.System_Settings;
import com.sms.mgmt.modules.systemsettings.repository.System_Settings_Repository;
import jakarta.persistence.EntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SystemSettingService {
     private final System_Settings_Repository repository;
     private final EntityManager em;


    public SystemSettingService(System_Settings_Repository  repository, EntityManager em) {
        this.repository = repository;
        this.em = em;
    }

    public SystemSettingResponse create(SystemSettingRequest request) {

        if (repository.existsBySettingKey(request.getSettingKey())) {
            throw new DuplicateResourceException(
                    "Setting key already exists: " + request.getSettingKey()
            );
        }
          System_Settings setting = new System_Settings();

    setting.setSettingKey(request.getSettingKey());
    setting.setSettingValue(request.getSettingValue());
    setting.setDescription(request.getDescription());
    setting.setActive(request.getActive());


        System_Settings saved=repository.saveAndFlush(setting);
        em.refresh(saved);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List <SystemSettingResponse> getAll() {
        return repository.findByIsDeletedFalse()
            .stream()
            .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SystemSettingResponse getById(Long id) {
        System_Settings setting = repository.findByIdAndIsDeletedFalse(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Setting not found with ID: " + id
                    )
            );
            return toResponse(setting);
    }

    public SystemSettingResponse update(Long id, SystemSettingRequest request) {

        System_Settings existing = repository.findByIdAndIsDeletedFalse(id).orElseThrow(() ->
                    new IllegalArgumentException(
                            "Setting not found with ID: " + id
                    )
            );;

       existing.setSettingValue(request.getSettingValue());
    existing.setDescription(request.getDescription());
    existing.setActive(request.getActive());

    em.flush();
    em.refresh(existing);

    return toResponse(existing);
    }

    public void delete(Long id) {
        System_Settings existing = repository.findByIdAndIsDeletedFalse(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Setting not found with ID: " + id));

    existing.setIsDeleted(true);
    existing.setDeletedAt(LocalDateTime.now());

    repository.save(existing);
    }
private SystemSettingResponse toResponse(System_Settings setting) {
    return new SystemSettingResponse(
            setting.getId(),
            setting.getSettingKey(),
            setting.getSettingValue(),
            setting.getDescription(),
            setting.getActive(),
            setting.getCreatedAt(),
            setting.getUpdatedAt()
    );
}

public SystemSettingResponse restore(Long id) {

    System_Settings setting = repository.findByIdAndIsDeletedTrue(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Deleted setting not found with ID: " + id));

    setting.setIsDeleted(false);
    setting.setDeletedAt(null);

    System_Settings restored = repository.saveAndFlush(setting);

    return toResponse(restored);
}

public Page <SystemSettingResponse> getAll(Pageable pageable) {

    return repository.findByIsDeletedFalse(pageable)
            .map(this::toResponse);
}

public Page<SystemSettingResponse> search(
        String keyword,
        Pageable pageable) {

    return repository
            .findByIsDeletedFalseAndSettingKeyContainingIgnoreCase(
                    keyword, pageable)
            .map(this::toResponse);
}

public Page<SystemSettingResponse> filter(
        Boolean active,
        String keyword,
        Pageable pageable) {

    if (keyword != null && !keyword.isBlank()) {
        return repository
                .findByIsDeletedFalseAndActiveAndSettingKeyContainingIgnoreCase(
                        active, keyword.trim(), pageable)
                .map(this::toResponse);
    }

    return repository.findByIsDeletedFalseAndActive(active, pageable)
            .map(this::toResponse);
}
}
