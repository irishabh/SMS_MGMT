package com.sms.mgmt.modules.usermanagement.dto;


import com.sms.mgmt.modules.usermanagement.entity.AccountStatus;
import java.time.LocalDateTime;

public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String mobileNumber;
    private String firstName;
    private String lastName;
    private AccountStatus accountStatus;
    private Boolean emailVerified;
    private Boolean mobileVerified;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserResponse(
            Long id,
            String username,
            String email,
            String mobileNumber,
            String firstName,
            String lastName,
            AccountStatus accountStatus,
            Boolean emailVerified,
            Boolean mobileVerified,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {

        this.id = id;
        this.username = username;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountStatus = accountStatus;
        this.emailVerified = emailVerified;
        this.mobileVerified = mobileVerified;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getMobileNumber() { return mobileNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public AccountStatus getAccountStatus() { return accountStatus; }
    public Boolean getEmailVerified() { return emailVerified; }
    public Boolean getMobileVerified() { return mobileVerified; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
