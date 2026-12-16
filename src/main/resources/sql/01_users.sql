CREATE TABLE users
(
    id            BIGSERIAL PRIMARY KEY,
    email         VARCHAR(255) NOT NULL UNIQUE,
    password      VARCHAR(255) NOT NULL,
    name          VARCHAR(255),
    referral_code VARCHAR(255),
    account_type VARCHAR(20) NOT NULL,
    role         VARCHAR(10) NOT NULL DEFAULT 'USER'
);