CREATE TABLE IF NOT EXISTS tbl_m_users (
    id         BIGSERIAL    PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    email      VARCHAR(255) NOT NULL UNIQUE,
    dept_cd    CHARACTER(2) NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS tbl_m_department (
    dept_id    BIGSERIAL    PRIMARY KEY,
    dept_cd    CHARACTER(2) NOT NULL,
    dept_name  VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);
