
CREATE TABLE endpoints (
       id BIGSERIAL PRIMARY KEY,
       workspace_id BIGINT NOT NULL,
       url VARCHAR(2048) NOT NULL,
       secret VARCHAR(100) NOT NULL,
       created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

       FOREIGN KEY (workspace_id)
           REFERENCES workspaces(id)
           ON DELETE CASCADE
);

CREATE TABLE subscriptions (
       id BIGSERIAL PRIMARY KEY,
       endpoint_id BIGINT NOT NULL,
       event_type VARCHAR(100) NOT NULL,

       UNIQUE (endpoint_id, event_type),

       FOREIGN KEY (endpoint_id)
           REFERENCES endpoints(id)
           ON DELETE CASCADE
);

CREATE TABLE events (
        id BIGSERIAL PRIMARY KEY,
        workspace_id BIGINT NOT NULL,
        event_type VARCHAR(100) NOT NULL,
        payload JSONB NOT NULL,
        created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

        FOREIGN KEY (workspace_id)
            REFERENCES workspaces(id)
            ON DELETE CASCADE
);
