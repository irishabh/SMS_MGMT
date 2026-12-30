package com.sms.mgmt.modules.usermanagement.service;

import com.sms.mgmt.common.exception.DuplicateResourceException;
import com.sms.mgmt.common.exception.ResourceNotFoundException;
import com.sms.mgmt.modules.usermanagement.dto.UserCreateRequest;
import com.sms.mgmt.modules.usermanagement.dto.UserResponse;
import com.sms.mgmt.modules.usermanagement.dto.UserUpdateRequest;
import com.sms.mgmt.modules.usermanagement.entity.AccountStatus;
import com.sms.mgmt.modules.usermanagement.entity.User;
import com.sms.mgmt.modules.usermanagement.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse create(UserCreateRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException(
                    "Username already exists");
        }

        if (request.getEmail() != null
                && !request.getEmail().isBlank()
                && userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists");
        }

        if (request.getMobileNumber() != null
                && !request.getMobileNumber().isBlank()
                && userRepository.existsByMobileNumber(
                        request.getMobileNumber())) {
            throw new DuplicateResourceException(
                    "Mobile number already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername().trim());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword()));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        user.setAccountStatus(AccountStatus.ACTIVE);
        user.setEmailVerified(false);
        user.setMobileVerified(false);
        user.setAccountLocked(false);
        user.setPasswordChangedAt(LocalDateTime.now());

        return toResponse(userRepository.save(user));
    }
    private UserResponse toResponse(User user) {
    return new UserResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getMobileNumber(),
            user.getFirstName(),
            user.getLastName(),
            user.getAccountStatus(),
            user.getEmailVerified(),
            user.getMobileVerified(),
            user.getCreatedAt(),
            user.getUpdatedAt()
    );
}

public Page <UserResponse> getAll(Pageable pageable) {
    return userRepository.findByIsDeletedFalse(pageable)
            .map(this::toResponse);
}

public Page<UserResponse> search(String keyword, Pageable pageable) {
    return userRepository
            .findByIsDeletedFalseAndUsernameContainingIgnoreCase(
                    keyword, pageable)
            .map(this::toResponse);
}

public Page<UserResponse> getByStatus(
        AccountStatus status, Pageable pageable) {

    return userRepository
            .findByIsDeletedFalseAndAccountStatus(status, pageable)
            .map(this::toResponse);
}

public UserResponse getById(Long id) {
    User user = userRepository.findByIdAndIsDeletedFalse(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "User not found with ID: " + id
                    )
            );

    return toResponse(user);
}

@Transactional
public UserResponse update(Long id, UserUpdateRequest request) {

    User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "User not found with ID: " + id
            ));

    String email = request.getEmail();
    String mobile = request.getMobileNumber();

    if (email != null && !email.isBlank()) {
        email = email.trim().toLowerCase();

        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateResourceException("Email already exists");
        }
    } else {
        email = null;
    }

    if (mobile != null && !mobile.isBlank()) {
        mobile = mobile.trim();

        if (userRepository.existsByMobileNumberAndIdNot(mobile, id)) {
            throw new DuplicateResourceException("Mobile number already exists");
        }
    } else {
        mobile = null;
    }

    user.setEmail(email);
    user.setMobileNumber(mobile);
    user.setFirstName(request.getFirstName().trim());
    user.setLastName(
            request.getLastName() == null
                    ? null : request.getLastName().trim()
    );

    return toResponse(userRepository.save(user));
}

@Transactional
public void delete(Long id) {

    User user = userRepository.findByIdAndIsDeletedFalse(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "User not found with ID: " + id
            ));

    user.setIsDeleted(true);
    user.setDeletedAt(LocalDateTime.now());

    userRepository.save(user);
}

@Transactional
public UserResponse restore(Long id) {

    User user = userRepository.findByIdAndIsDeletedTrue(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Deleted user not found with ID: " + id
            ));

    user.setIsDeleted(false);
    user.setDeletedAt(null);

    return toResponse(userRepository.save(user));
}

public Page<UserResponse> getDeletedUsers(Pageable pageable) {
    return userRepository.findByIsDeletedTrue(pageable)
            .map(this::toResponse);
}

}

