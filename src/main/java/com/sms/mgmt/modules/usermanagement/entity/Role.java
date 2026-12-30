package com.sms.mgmt.modules.usermanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Data
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    @Column( name = "role_code", nullable = false, unique = true, length = 50 )
    private String roleCode;

    @Column( name = "role_name", nullable = false, length = 100 )
    private String roleName;

    @Column( name = "description", length = 500 )
    private String description;

    @Column( name = "is_system_role", nullable = false )
    private Boolean systemRole = false;

    @Column( name = "is_active", nullable = false )
    private Boolean active = true;

    @CreationTimestamp
    @Column( name = "created_at", nullable = false, updatable = false )
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column( name = "updated_at", nullable = false )
    private LocalDateTime updatedAt;
}