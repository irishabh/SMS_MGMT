
-- =====================================================
-- SMS ENTERPRISE
-- Migration Version : V1
-- Description       : Create System Settings Table
-- Database          : MySQL 8.0
-- Storage Engine    : InnoDB
-- =====================================================

CREATE TABLE IF NOT EXISTS system_settings (

    -- Primary Key
    id BIGINT NOT NULL AUTO_INCREMENT,

    -- Setting Information
    setting_key VARCHAR(100) NOT NULL,
    setting_value TEXT DEFAULT NULL,
    description VARCHAR(500) DEFAULT NULL,

    -- Status
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    -- Audit Information
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    -- Constraints
    CONSTRAINT pk_system_settings
        PRIMARY KEY (id),

    CONSTRAINT uk_system_settings_key
        UNIQUE (setting_key),

    -- Indexes
    INDEX idx_system_settings_active (is_active)

)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;
