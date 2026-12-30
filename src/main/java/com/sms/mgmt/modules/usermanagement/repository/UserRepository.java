package com.sms.mgmt.modules.usermanagement.repository;

import com.sms.mgmt.modules.usermanagement.entity.AccountStatus;
import com.sms.mgmt.modules.usermanagement.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User, Long> {

    Optional < User > findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findByMobileNumber(String mobileNumber);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByMobileNumber(String mobileNumber);

    Page <User> findByUsernameContainingIgnoreCase(
        String username, Pageable pageable);

Page<User> findByAccountStatus(
        AccountStatus accountStatus, Pageable pageable);

Optional<User> findById(Long id);

boolean existsByEmailAndIdNot(String email, Long id);

boolean existsByMobileNumberAndIdNot(String mobileNumber, Long id);

Page<User> findByIsDeletedFalse(Pageable pageable);

Optional<User> findByIdAndIsDeletedFalse(Long id);

Optional<User> findByIdAndIsDeletedTrue(Long id);

Page<User> findByIsDeletedFalseAndUsernameContainingIgnoreCase(
        String username, Pageable pageable);

Page<User> findByIsDeletedFalseAndAccountStatus(
        AccountStatus accountStatus, Pageable pageable);

boolean existsByEmailAndIdNotAndIsDeletedFalse(
        String email, Long id);

boolean existsByMobileNumberAndIdNotAndIsDeletedFalse(
        String mobileNumber, Long id);

Page<User> findByIsDeletedTrue(Pageable pageable);
}
