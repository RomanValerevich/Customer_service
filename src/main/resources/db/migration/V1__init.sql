CREATE TABLE IF NOT EXISTS contacts (
    id BIGSERIAL PRIMARY KEY,
    phone VARCHAR(32) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS clients (
    client_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(128) NOT NULL,
    last_name VARCHAR(128) NOT NULL,
    contact_id BIGINT,
    CONSTRAINT fk_client_contact
        FOREIGN KEY (contact_id)
        REFERENCES contacts (id)
);

CREATE INDEX IF NOT EXISTS idx_clients_contact_id ON clients (contact_id);
