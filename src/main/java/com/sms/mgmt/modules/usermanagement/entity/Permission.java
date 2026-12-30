package com.sms.mgmt.modules.usermanagement.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "permissions")
public class Permission {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    @Column( name = "permission_code", nullable = false,
            unique = true, length = 100 )
    private String permissionCode;

    @Column( name = "permission_name", nullable = false, length = 150 )
    private String permissionName;

    @Column( name = "module_name", nullable = false, length = 100 )
    private String moduleName;

    @Column( name = "description", length = 500 )
    private String description;

    @Column( name = "is_active", nullable = false )
    private Boolean active = true;

    @CreationTimestamp
    @Column( name = "created_at", nullable = false, updatable = false )
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column( name = "updated_at", nullable = false )
    private LocalDateTime updatedAt;
}