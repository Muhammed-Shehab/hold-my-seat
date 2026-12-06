CREATE TABLE events (
                        id          BIGSERIAL PRIMARY KEY,
                        name        VARCHAR(255) NOT NULL,
                        description TEXT,
                        venue       VARCHAR(255) NOT NULL,
                        starts_at   TIMESTAMPTZ NOT NULL,
                        status      VARCHAR(20) NOT NULL DEFAULT 'DRAFT'
                                        CHECK (status IN ('DRAFT', 'ON_SALE', 'CLOSED')),
                        created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);