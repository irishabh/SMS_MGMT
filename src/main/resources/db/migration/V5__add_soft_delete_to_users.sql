ALTER TABLE users
ADD COLUMN is_deleted TINYINT(1) NOT NULL DEFAULT 0,
ADD COLUMN deleted_at DATETIME NULL;

CREATE INDEX idx_users_is_deleted
ON users(is_deleted);