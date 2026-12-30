package com.sms.mgmt.modules.systemsettings.repository;

import com.sms.mgmt.modules.systemsettings.entity.System_Settings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface System_Settings_Repository  extends JpaRepository <System_Settings, Long> {
    Optional < System_Settings> findBySettingKey(String settingKey);

    List <System_Settings> findByActiveTrue();

    boolean existsBySettingKey(String settingKey);

       List<System_Settings> findByIsDeletedFalse();

    Optional<System_Settings> findByIdAndIsDeletedFalse(Long id);

    Optional<System_Settings> findByIdAndIsDeletedTrue(Long id);

    List<System_Settings> findByActiveTrueAndIsDeletedFalse();

    boolean existsBySettingKeyAndIsDeletedFalse(String settingKey);

    Page <System_Settings> findByIsDeletedFalse(Pageable pageable);

    Page<System_Settings> findByIsDeletedFalseAndSettingKeyContainingIgnoreCase(
        String settingKey,
        Pageable pageable
);
    Page<System_Settings> findByIsDeletedFalseAndActive(
        Boolean active,
        Pageable pageable
);

Page<System_Settings> findByIsDeletedFalseAndActiveAndSettingKeyContainingIgnoreCase(
        Boolean active,
        String settingKey,
        Pageable pageable
);
}
