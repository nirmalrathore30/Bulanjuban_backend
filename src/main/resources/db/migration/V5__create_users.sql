CREATE TYPE user_role AS ENUM ('ADMIN', 'EDITOR');

CREATE TABLE users (
    id         BIGSERIAL PRIMARY KEY,
    email      VARCHAR(255) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    role       user_role NOT NULL DEFAULT 'EDITOR',
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
